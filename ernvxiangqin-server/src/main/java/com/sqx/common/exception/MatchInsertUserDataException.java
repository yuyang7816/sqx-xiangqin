package com.sqx.common.exception;

import com.sqx.common.utils.Result;
import lombok.Data;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@Data
public class MatchInsertUserDataException extends RuntimeException {

    private String msg;
    private int code = 500;

    //对该异常类的构造方法进行补充，不写的化会默认只有一个无参构造
    public MatchInsertUserDataException(String msg) {
        super(msg);
        this.msg = msg;
    }

    public MatchInsertUserDataException(String msg, int code) {
        super(msg);
        this.msg = msg;
        this.code = code;
    }

    public MatchInsertUserDataException(String msg, Throwable e) {
        super(msg, e);
        this.msg = msg;
    }

    public MatchInsertUserDataException(String msg, int code, Throwable e) {
        super(msg, e);
        this.msg = msg;
        this.code = code;
    }
}
