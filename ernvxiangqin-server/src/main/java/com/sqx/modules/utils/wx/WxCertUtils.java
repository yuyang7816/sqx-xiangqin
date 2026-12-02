package com.sqx.modules.utils.wx;

import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang.StringUtils;

import java.io.File;
import java.io.FileInputStream;
import java.security.KeyStore;
import java.security.cert.X509Certificate;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Enumeration;

/**
 * 微信支付 API 证书工具
 */
@Slf4j
public class WxCertUtils {

    /**
     * 将配置路径解析为实际的 .p12 文件路径
     */
    public static String resolveCertFile(String pathOrDir) {
        if (StringUtils.isBlank(pathOrDir)) {
            return null;
        }
        String trimmed = pathOrDir.trim();
        File file = new File(trimmed);
        if (file.isFile() && trimmed.endsWith(".p12")) {
            return file.getAbsolutePath();
        }
        File direct = new File(trimmed, "apiclient_cert.p12");
        if (direct.isFile()) {
            return direct.getAbsolutePath();
        }
        File nested = new File(trimmed, "service/apiclient_cert.p12");
        if (nested.isFile()) {
            return nested.getAbsolutePath();
        }
        return trimmed;
    }

    /**
     * 校验证书能否加载、是否过期，并输出诊断信息
     */
    public static void validateCert(String certPath, String mchId) throws Exception {
        KeyStore keyStore = KeyStore.getInstance("PKCS12");
        try (FileInputStream instream = new FileInputStream(certPath)) {
            keyStore.load(instream, mchId.trim().toCharArray());
        }

        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date now = new Date();
        boolean foundCert = false;

        Enumeration<String> aliases = keyStore.aliases();
        while (aliases.hasMoreElements()) {
            String alias = aliases.nextElement();
            if (!keyStore.isKeyEntry(alias)) {
                continue;
            }
            X509Certificate cert = (X509Certificate) keyStore.getCertificate(alias);
            if (cert == null) {
                continue;
            }
            foundCert = true;
            Date notAfter = cert.getNotAfter();
            log.info("微信证书信息 alias={} subject={} serial={} 生效={} 过期={}",
                    alias,
                    cert.getSubjectDN().getName(),
                    cert.getSerialNumber().toString(16),
                    sdf.format(cert.getNotBefore()),
                    sdf.format(notAfter));

            if (now.after(notAfter)) {
                throw new IllegalStateException("证书已过期(过期时间: " + sdf.format(notAfter)
                        + ")，请登录微信商户平台重新下载 apiclient_cert.p12 并替换服务器文件");
            }
        }

        if (!foundCert) {
            throw new IllegalStateException("证书文件中未找到有效密钥条目，请确认 apiclient_cert.p12 文件完整");
        }
    }
}
