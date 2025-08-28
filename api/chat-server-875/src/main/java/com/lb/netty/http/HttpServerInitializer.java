package com.lb.netty.http;

import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.http.HttpServerCodec;

/**
 * @Title: HttpServerInitializer
 * @Author Wood
 * @Package com.lb.netty
 * @Date 2025/8/28 9:25
 * @description: 初始化器，channel注册后，会执行里面的相应的初始化方法
 */
public class HttpServerInitializer extends ChannelInitializer<SocketChannel> {

    @Override
    protected void initChannel(SocketChannel socketChannel) throws Exception {
        // 通过SocketChannel获得对应的管道
        ChannelPipeline pipeline = socketChannel.pipeline();

        // 通过管道，添加handler处理器
        pipeline.addLast("HttpServerCodec",new HttpServerCodec());

        pipeline.addLast("HttpHandler",new HttpHandler());
    }
}
