package com.lb.netty;

import com.lb.netty.http.HttpServerInitializer;
import com.lb.netty.websocket.WSServerInitializer;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ChannelFuture;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;

/**
 * @Title: ChatServer
 * @Author Wood
 * @Package com.lb.netty
 * @Date 2025/8/28 8:59
 * @description: Netty服务的启动类
 */
public class ChatServer {
    public static void main(String[] args) throws InterruptedException {
        // 定义主从线程组
        // 定义主线程池，用于接受客户端的连接，但是不做任何处理
        EventLoopGroup bossGroup = new NioEventLoopGroup();
        // 定义从线程池，处理主线程池交过来的任务
        EventLoopGroup workerGroup = new NioEventLoopGroup();

        try {
            // 构建Netty服务器
            ServerBootstrap server = new ServerBootstrap(); // 服务的启动类
            server.group(bossGroup,workerGroup)             // 把主从线程池组放入到启动类中
                    .channel(NioServerSocketChannel.class)    // 设置双向Nio的双向通道
                    .childHandler(new WSServerInitializer());    // 设置处理器，用于处理workerGroup

            // 启动server，并且绑定端口875，同时启动方式为同步
            ChannelFuture channelFuture = server.bind(875).sync();

            // 监听关闭的channel
            channelFuture.channel().closeFuture().sync();
        } finally {
            // 优雅的关闭线程池组
            bossGroup.shutdownGracefully();
            workerGroup.shutdownGracefully();
        }

    }
}
