package com.sqx.common.exception;

import com.sqx.common.utils.Result;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class MatchInsertUserDataHandler {
    private Logger logger = LoggerFactory.getLogger(getClass());

    /**
     * 处理自定义异常
     */
    @ExceptionHandler(MatchInsertUserDataException.class)
    public Result handleException(MatchInsertUserDataException e){
        Result r = new Result();
        r.put("code", e.getCode());
        r.put("msg", e.getMessage());

        return r;
    }
}
