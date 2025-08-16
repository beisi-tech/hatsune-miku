package com.karson.admin.config.satoken;

import cn.dev33.satoken.SaManager;
import cn.dev33.satoken.context.SaHolder;
import cn.dev33.satoken.context.model.SaRequest;
import cn.dev33.satoken.exception.SaTokenException;
import cn.dev33.satoken.filter.SaServletFilter;

import cn.dev33.satoken.jwt.StpLogicJwtForSimple;
import cn.dev33.satoken.router.SaHttpMethod;
import cn.dev33.satoken.router.SaRouter;
import cn.dev33.satoken.stp.StpLogic;
import cn.dev33.satoken.stp.StpUtil;

import cn.hutool.json.JSONUtil;
import com.karson.common.exception.ExceptionCodeEnum;
import com.karson.common.response.CommonResult;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;


@Slf4j
@Configuration
public class SaTokenConfigure implements WebMvcConfigurer {

    // Sa-Token 整合 jwt (Simple 简单模式)
    @Bean
    public StpLogic getStpLogicJwt() {
        return new StpLogicJwtForSimple();
    }

    /**
     * 注册 [Sa-Token 全局过滤器]
     */
    @Bean
    public SaServletFilter getSaServletFilter() {
        return new SaServletFilter()
                // 指定 [拦截路由] 与 [放行路由]
                .addInclude("/**")
                // 登录认证 -- 拦截所有路由，并排除/user/login 用于开放登录
                .addExclude("/api/admin/login")
                .addExclude("/favicon.ico")
//                .addExclude("*.js")
//                .addExclude("*.css")
//                .addExclude("*.html")
//                .addExclude("/swagger-resources")
//                .addExclude("/webjars/**")
//                .addExclude("/v3/api-docs/**")
                // 认证函数: 每次请求执行
                .setAuth(obj -> {
                    SaManager.getLog().debug("----- 请求path={}  提交token={}", SaHolder.getRequest().getRequestPath(), StpUtil.getTokenValue());
                    // ...
                    SaRouter.match("/**")    // 拦截的 path 列表，可以写多个 */
                            .notMatch("/*.html")
                            .notMatch("/api/admin/login")
                            .notMatch("/api/admin/register")
                            .notMatch("/swagger-resources")
                            .notMatch("/webjars/**")        // css 文件都和js文件都在这里
                            .notMatch("/.well-known/**")
                            .notMatch("/v3/api-docs/**")
                            .check(r -> StpUtil.checkLogin());
                    // 根据路由划分模块，不同模块不同鉴权
                    //内部系统的登录权限
                    //SaRouter.match("/inner/cam/**", r -> StpUtil.checkPermission("inner.cam"));
                    //SaRouter.match("/inner/cds/**", r -> StpUtil.checkPermission("inner.cds"));
                    //SaRouter.match("/inner/cim/**", r -> StpUtil.checkPermission("inner.cim"));
                    //SaRouter.match("/inner/ads/**", r -> StpUtil.checkPermission("inner.ads"));
                    //SaRouter.match("/inner/rs/**", r -> StpUtil.checkPermission("inner.rs"));
                    //SaRouter.match("/inner/clw/**", r -> StpUtil.checkPermission("inner.clw"));

                    //外部系统登录权限
                    //SaRouter.match("/out/wb/**", r -> StpUtil.checkPermission("out.wb"));
                    //SaRouter.match("/out/cm/**", r -> StpUtil.checkPermission("out.cm"));
                    //SaRouter.match("/out/cds/**", r -> StpUtil.checkPermission("out.cds"));
                    //SaRouter.match("/out/rs/**", r -> StpUtil.checkPermission("out.rs"));
                    //SaRouter.match("/out/ads/**", r -> StpUtil.checkPermission("out.ads"));
                    // 更多拦截处理方式，请参考“路由拦截式鉴权”章节 */
                })

                // 异常处理函数：每次认证函数发生异常时执行此函数
                .setError(e1 -> {
                    log.error("sa-token异常:{}", e1.getMessage());
                    // 设置响应头
                    SaHolder.getResponse().setHeader("Content-Type", "application/json;charset=UTF-8");
                    /**
                     * sa-token登录相关异常处理
                     * https://sa-token.cc/v/v1.36.0/doc.html#/fun/exception-code
                     */
//                    log.error("sa-token异常:{}", e1.getMessage());
                    SaHolder.getResponse().setHeader("Content-Type", "application/json;charset=UTF-8");
                    CommonResult<?> result = error(e1);
                    String jsonResult = JSONUtil.toJsonStr(result);
                    log.info("Returning error response: {}", jsonResult);  // Add this line
                    return jsonResult;
                })

                // 前置函数：在每次认证函数之前执行
                .setBeforeAuth(obj -> {
                    // 获得客户端domain
                    SaRequest request = SaHolder.getRequest();
                    String origin = request.getHeader("Origin");
                    if (origin == null) {
                        origin = request.getHeader("Referer");
                    }
                    // ---------- 设置一些安全响应头 ----------
                    SaHolder.getResponse()
                            // 服务器名称
                            //.setServer("sa-server")
                            // 是否可以在iframe显示视图： DENY=不可以 | SAMEORIGIN=同域下可以 | ALLOW-FROM uri=指定域名下可以
                            .setHeader("X-Frame-Options", "SAMEORIGIN")
                            // 是否启用浏览器默认XSS防护： 0=禁用 | 1=启用 | 1; mode=block 启用, 并在检查到XSS攻击时，停止渲染页面
                            .setHeader("X-XSS-Protection", "1; mode=block")
                            // 禁用浏览器内容嗅探
                            .setHeader("X-Content-Type-Options", "nosniff")
                            // ---------- 设置跨域响应头 ----------
                            // 允许指定域访问跨域资源
                            .setHeader("Access-Control-Allow-Origin", origin)
                            // 允许所有请求方式
                            .setHeader("Access-Control-Allow-Methods", "POST, GET, OPTIONS, DELETE, HEAD,PUT")
                            // 允许的header参数
                            .setHeader("Access-Control-Allow-Headers", "access-control-allow-origin, authority, content-type, version-info, X-Requested-With,token,storage-type")
                            .setHeader("Access-Control-Allow-Credentials", "true")
                            // 有效时间
                            .setHeader("Access-Control-Max-Age", "3600");

                    // 如果是预检请求，则立即返回到前端
                    SaRouter.match(SaHttpMethod.OPTIONS)
                            .free(r -> {
                                log.info("--------OPTIONS预检请求，不做处理,直接返回响应状态码为200");
                                SaHolder.getResponse().setStatus(HttpServletResponse.SC_OK);
                            })
                            .back();
                });
    }

    public CommonResult error(Throwable e1) {
        if (e1 instanceof SaTokenException e) {
            // 根据不同异常细分状态码返回不同的提示
            if (e.getCode() == 11001) {
                return CommonResult.failed("未能读取到有效Token");
            }
            if (e.getCode() == 11002) {
                return CommonResult.failed("登录时的账号为空");
            }
            if (e.getCode() == 11011) {
                return CommonResult.failed(ExceptionCodeEnum.UNAUTHORIZED,"未能读取到有效Token");
            }
            if (e.getCode() == 11012) {
                return CommonResult.failed(ExceptionCodeEnum.UNAUTHORIZED,"Token无效");
            }
            if (e.getCode() == 11013) {
                return CommonResult.failed(ExceptionCodeEnum.UNAUTHORIZED,"Token已过期");
            }
            if (e.getCode() == 11014) {
                return CommonResult.failed(ExceptionCodeEnum.UNAUTHORIZED,"Token已被顶下线");
            }
            if (e.getCode() == 11015) {
                return CommonResult.failed(ExceptionCodeEnum.UNAUTHORIZED,"Token已被踢下线");
            }
            if (e.getCode() == 11016) {
                return CommonResult.failed("Token已被冻结");
            }
            if (e.getCode() == 11017) {
                return CommonResult.failed("未按照指定前缀提交token");
            }
            if (e.getCode() == 11041) {
                return CommonResult.failed("缺少指定的角色");
            }
            if (e.getCode() == 11051) {
                return CommonResult.failed("缺少指定的权限");
            }
            if (e.getCode() == 11061) {
                return CommonResult.failed("当前账号未通过服务封禁校验");
            }
            if (e.getCode() == 11062) {
                return CommonResult.failed("提供要解禁的账号无效");
            }
            if (e.getCode() == 12001) {
                return CommonResult.failed("请求中缺少指定的参数");
            }
            if (e.getCode() == 12111) {
                return CommonResult.failed("密码md5加密异常");
            }
            if (e.getCode() == 30201) {
                return CommonResult.failed("对jwt字符串解析失败");
            }
            if (e.getCode() == 30202) {
                return CommonResult.failed("此jwt的签名无效");
            }
            if (e.getCode() == 30203) {
                return CommonResult.failed("此jwt的loginType字段不符合预期");
            }
            if (e.getCode() == 30204) {
                return CommonResult.failed("此jwt已超时");
            }
            if (e.getCode() == 30205) {
                return CommonResult.failed("没有配置jwt秘钥");
            }
            if (e.getCode() == 30206) {
                return CommonResult.failed("登录时提供的账号为空");
            }
            // 更多 code 码判断 ...
            // 默认的提示
            return CommonResult.failed("登录异常，请联系管理员处理...");
        }
        return CommonResult.failed(e1.getMessage());
    }

}