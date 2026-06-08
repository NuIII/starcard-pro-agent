package com.starcard.server;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * 项目的启动类
 *
 * 如果你碰到启动的问题，请认真阅读 https://doc.starcarder.cn/quick-start/ 文章
 * 如果你碰到启动的问题，请认真阅读 https://doc.starcarder.cn/quick-start/ 文章
 * 如果你碰到启动的问题，请认真阅读 https://doc.starcarder.cn/quick-start/ 文章
 *
 * @author 星卡
 */
@SuppressWarnings("SpringComponentScan") // 忽略 IDEA 无法识别 ${starcard.info.base-package}
@SpringBootApplication(scanBasePackages = {"${starcard.info.base-package}.server", "${starcard.info.base-package}.module"})
public class StarcardServerApplication {

    public static void main(String[] args) {
        // 如果你碰到启动的问题，请认真阅读 https://doc.starcarder.cn/quick-start/ 文章
        // 如果你碰到启动的问题，请认真阅读 https://doc.starcarder.cn/quick-start/ 文章
        // 如果你碰到启动的问题，请认真阅读 https://doc.starcarder.cn/quick-start/ 文章

        SpringApplication.run(StarcardServerApplication.class, args);
//        new SpringApplicationBuilder(StarcardServerApplication.class)
//                .applicationStartup(new BufferingApplicationStartup(20480))
//                .run(args);

        // 如果你碰到启动的问题，请认真阅读 https://doc.starcarder.cn/quick-start/ 文章
        // 如果你碰到启动的问题，请认真阅读 https://doc.starcarder.cn/quick-start/ 文章
        // 如果你碰到启动的问题，请认真阅读 https://doc.starcarder.cn/quick-start/ 文章
    }

}
