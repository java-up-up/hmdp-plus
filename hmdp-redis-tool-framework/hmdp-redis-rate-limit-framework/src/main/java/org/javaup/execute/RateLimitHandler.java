package org.javaup.execute;
import org.javaup.ratelimit.extension.RateLimitScene;

/**
 * @program: 黑马点评-plus升级版实战项目。添加 阿星不是程序员 微信，添加时备注 点评 来获取项目的完整资料
 * @description: 限流执行 接口
 * @author: 阿星不是程序员
 **/
public interface RateLimitHandler {
   
    /**
     * 执行限流
     * @param voucherId 优惠券id
     * @param userId 用户id
     * @param scene 限流参数
     * */
    void execute(Long voucherId, Long userId, RateLimitScene scene);
}
