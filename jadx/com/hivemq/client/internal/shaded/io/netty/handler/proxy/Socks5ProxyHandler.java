package com.hivemq.client.internal.shaded.io.netty.handler.proxy;

import android.support.v4.media.c;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelHandlerContext;
import com.hivemq.client.internal.shaded.io.netty.channel.ChannelPipeline;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.DefaultSocks5CommandRequest;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.DefaultSocks5InitialRequest;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.DefaultSocks5PasswordAuthRequest;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5AddressType;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5AuthMethod;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5ClientEncoder;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5CommandResponse;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5CommandResponseDecoder;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5CommandStatus;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5CommandType;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5InitialRequest;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5InitialResponse;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5InitialResponseDecoder;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponse;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5PasswordAuthResponseDecoder;
import com.hivemq.client.internal.shaded.io.netty.handler.codec.socksx.v5.Socks5PasswordAuthStatus;
import com.hivemq.client.internal.shaded.io.netty.util.NetUtil;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Arrays;
import java.util.Collections;

/* JADX INFO: loaded from: classes5.dex */
public final class Socks5ProxyHandler extends ProxyHandler {
    private static final Socks5InitialRequest INIT_REQUEST_NO_AUTH;
    private static final Socks5InitialRequest INIT_REQUEST_PASSWORD;
    private String decoderName;
    private String encoderName;
    private final String password;
    private final String username;
    private static final String AUTH_PASSWORD = "password";
    private static final String PROTOCOL = "socks5";

    static {
        Socks5AuthMethod socks5AuthMethod = Socks5AuthMethod.NO_AUTH;
        INIT_REQUEST_NO_AUTH = new DefaultSocks5InitialRequest(Collections.singletonList(socks5AuthMethod));
        INIT_REQUEST_PASSWORD = new DefaultSocks5InitialRequest(Arrays.asList(socks5AuthMethod, Socks5AuthMethod.PASSWORD));
    }

    public Socks5ProxyHandler(SocketAddress socketAddress) {
        this(socketAddress, null, null);
    }

    private void sendConnectCommand(ChannelHandlerContext channelHandlerContext) throws Exception {
        String hostAddress;
        Socks5AddressType socks5AddressType;
        InetSocketAddress inetSocketAddress = (InetSocketAddress) destinationAddress();
        if (inetSocketAddress.isUnresolved()) {
            socks5AddressType = Socks5AddressType.DOMAIN;
            hostAddress = inetSocketAddress.getHostString();
        } else {
            hostAddress = inetSocketAddress.getAddress().getHostAddress();
            if (NetUtil.isValidIpV4Address(hostAddress)) {
                socks5AddressType = Socks5AddressType.IPv4;
            } else {
                if (!NetUtil.isValidIpV6Address(hostAddress)) {
                    throw new ProxyConnectException(exceptionMessage("unknown address type: " + StringUtil.simpleClassName(hostAddress)));
                }
                socks5AddressType = Socks5AddressType.IPv6;
            }
        }
        ChannelPipeline channelPipelinePipeline = channelHandlerContext.pipeline();
        String str = this.decoderName;
        channelPipelinePipeline.replace(str, str, new Socks5CommandResponseDecoder());
        sendToProxyServer(new DefaultSocks5CommandRequest(Socks5CommandType.CONNECT, socks5AddressType, hostAddress, inetSocketAddress.getPort()));
    }

    private Socks5AuthMethod socksAuthMethod() {
        return (this.username == null && this.password == null) ? Socks5AuthMethod.NO_AUTH : Socks5AuthMethod.PASSWORD;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.proxy.ProxyHandler
    protected void addCodec(ChannelHandlerContext channelHandlerContext) throws Exception {
        ChannelPipeline channelPipelinePipeline = channelHandlerContext.pipeline();
        String strName = channelHandlerContext.name();
        Socks5InitialResponseDecoder socks5InitialResponseDecoder = new Socks5InitialResponseDecoder();
        channelPipelinePipeline.addBefore(strName, null, socks5InitialResponseDecoder);
        this.decoderName = channelPipelinePipeline.context(socks5InitialResponseDecoder).name();
        String strA = c.a(new StringBuilder(), this.decoderName, ".encoder");
        this.encoderName = strA;
        channelPipelinePipeline.addBefore(strName, strA, Socks5ClientEncoder.DEFAULT);
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.proxy.ProxyHandler
    public String authScheme() {
        return socksAuthMethod() == Socks5AuthMethod.PASSWORD ? "password" : "none";
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.proxy.ProxyHandler
    protected boolean handleResponse(ChannelHandlerContext channelHandlerContext, Object obj) throws Exception {
        if (!(obj instanceof Socks5InitialResponse)) {
            if (!(obj instanceof Socks5PasswordAuthResponse)) {
                Socks5CommandResponse socks5CommandResponse = (Socks5CommandResponse) obj;
                if (socks5CommandResponse.status() == Socks5CommandStatus.SUCCESS) {
                    return true;
                }
                throw new ProxyConnectException(exceptionMessage("status: " + socks5CommandResponse.status()));
            }
            Socks5PasswordAuthResponse socks5PasswordAuthResponse = (Socks5PasswordAuthResponse) obj;
            if (socks5PasswordAuthResponse.status() == Socks5PasswordAuthStatus.SUCCESS) {
                sendConnectCommand(channelHandlerContext);
                return false;
            }
            throw new ProxyConnectException(exceptionMessage("authStatus: " + socks5PasswordAuthResponse.status()));
        }
        Socks5InitialResponse socks5InitialResponse = (Socks5InitialResponse) obj;
        Socks5AuthMethod socks5AuthMethodSocksAuthMethod = socksAuthMethod();
        Socks5AuthMethod socks5AuthMethodAuthMethod = socks5InitialResponse.authMethod();
        Socks5AuthMethod socks5AuthMethod = Socks5AuthMethod.NO_AUTH;
        if (socks5AuthMethodAuthMethod != socks5AuthMethod && socks5AuthMethodAuthMethod != socks5AuthMethodSocksAuthMethod) {
            throw new ProxyConnectException(exceptionMessage("unexpected authMethod: " + socks5InitialResponse.authMethod()));
        }
        if (socks5AuthMethodAuthMethod == socks5AuthMethod) {
            sendConnectCommand(channelHandlerContext);
        } else {
            if (socks5AuthMethodAuthMethod != Socks5AuthMethod.PASSWORD) {
                throw new Error();
            }
            ChannelPipeline channelPipelinePipeline = channelHandlerContext.pipeline();
            String str = this.decoderName;
            channelPipelinePipeline.replace(str, str, new Socks5PasswordAuthResponseDecoder());
            String str2 = this.username;
            if (str2 == null) {
                str2 = "";
            }
            String str3 = this.password;
            sendToProxyServer(new DefaultSocks5PasswordAuthRequest(str2, str3 != null ? str3 : ""));
        }
        return false;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.proxy.ProxyHandler
    protected Object newInitialMessage(ChannelHandlerContext channelHandlerContext) throws Exception {
        return socksAuthMethod() == Socks5AuthMethod.PASSWORD ? INIT_REQUEST_PASSWORD : INIT_REQUEST_NO_AUTH;
    }

    public String password() {
        return this.password;
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.proxy.ProxyHandler
    public String protocol() {
        return "socks5";
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.proxy.ProxyHandler
    protected void removeDecoder(ChannelHandlerContext channelHandlerContext) throws Exception {
        ChannelPipeline channelPipelinePipeline = channelHandlerContext.pipeline();
        if (channelPipelinePipeline.context(this.decoderName) != null) {
            channelPipelinePipeline.remove(this.decoderName);
        }
    }

    @Override // com.hivemq.client.internal.shaded.io.netty.handler.proxy.ProxyHandler
    protected void removeEncoder(ChannelHandlerContext channelHandlerContext) throws Exception {
        channelHandlerContext.pipeline().remove(this.encoderName);
    }

    public String username() {
        return this.username;
    }

    public Socks5ProxyHandler(SocketAddress socketAddress, String str, String str2) {
        super(socketAddress);
        if (str != null && str.isEmpty()) {
            str = null;
        }
        if (str2 != null && str2.isEmpty()) {
            str2 = null;
        }
        this.username = str;
        this.password = str2;
    }
}