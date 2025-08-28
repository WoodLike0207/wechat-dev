package com.lb.netty.websocket;

import com.lb.netty.http.HttpHandler;
import io.netty.channel.ChannelInitializer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.socket.SocketChannel;
import io.netty.handler.codec.http.HttpObjectAggregator;
import io.netty.handler.codec.http.HttpServerCodec;
import io.netty.handler.codec.http.websocketx.WebSocketServerProtocolHandler;
import io.netty.handler.stream.ChunkedWriteHandler;
import io.netty.handler.timeout.IdleStateHandler;

/**
 * @Title: HttpServerInitializer
 * @Author Wood
 * @Package com.lb.netty
 * @Date 2025/8/28 9:25
 * @description: 初始化器，channel注册后，会执行里面的相应的初始化方法
 */
public class WSServerInitializer extends ChannelInitializer<SocketChannel> {

    @Override
    protected void initChannel(SocketChannel socketChannel) throws Exception {
        // 通过SocketChannel获得对应的管道
        ChannelPipeline pipeline = socketChannel.pipeline();

        // 通过管道，添加handler处理器
        // http的编解码器
        pipeline.addLast(new HttpServerCodec());

        //对大数据流的处理
        pipeline.addLast(new ChunkedWriteHandler());

        // 对httpMessage进行聚合,聚合成为FullHttpRequest 或 FullHttpResponse
        pipeline.addLast(new HttpObjectAggregator(1024 * 64));

        // ============  以上是用于支持 http 协议相关的handler   ===================


        // ============ 增加心跳支持 start   ===================
        // 针对客户端，如果在1分钟没有向服务端发送读写心跳(ALL)，则主动断开连接
        // 如果是读空闲或者写空间，不做任何处理
        pipeline.addLast(new IdleStateHandler(8,
                10,
                300 * 60));

        pipeline.addLast(new HeartBeatHandler());

        // ============ 增加心跳支持 end   ===================



        // ============  以下是用于支持 websocket 协议相关的handler   ===================

        /**
         * WebSocket 服务器处理的协议，用于指定给客户端连接的时候访问路由：/ws
         */
        pipeline.addLast(new WebSocketServerProtocolHandler("/ws"));

        pipeline.addLast(new ChatHandler());
    }
}
