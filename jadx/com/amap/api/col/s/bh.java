package com.amap.api.col.s;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AMapCoreException.java */
/* JADX INFO: loaded from: classes3.dex */
public final class bh extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f70949a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f70950b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f70951c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f70952d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f70953e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f70954f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f70955g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f70956h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f70957i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<String, List<String>> f70958j;

    public bh(String str) {
        super(str);
        this.f70949a = "未知的错误";
        this.f70950b = "";
        this.f70951c = "";
        this.f70952d = "1900";
        this.f70953e = "UnknownError";
        this.f70954f = -1;
        this.f70955g = -1;
        this.f70956h = false;
        this.f70949a = str;
        if ("IO 操作异常 - IOException".equals(str)) {
            this.f70954f = 21;
            this.f70952d = "1902";
            this.f70953e = "IOException";
        } else if ("socket 连接异常 - SocketException".equals(str)) {
            this.f70954f = 22;
        } else if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.f70954f = 23;
            this.f70952d = "1802";
            this.f70953e = "SocketTimeoutException";
        } else if ("无效的参数 - IllegalArgumentException".equals(str)) {
            this.f70954f = 24;
            this.f70952d = "1901";
            this.f70953e = "IllegalArgumentException";
        } else if ("空指针异常 - NullPointException".equals(str)) {
            this.f70954f = 25;
            this.f70952d = "1903";
            this.f70953e = "NullPointException";
        } else if ("url异常 - MalformedURLException".equals(str)) {
            this.f70954f = 26;
            this.f70952d = "1803";
            this.f70953e = "MalformedURLException";
        } else if ("未知主机 - UnKnowHostException".equals(str)) {
            this.f70954f = 27;
            this.f70952d = "1804";
            this.f70953e = "UnknownHostException";
        } else if ("服务器连接失败 - UnknownServiceException".equals(str)) {
            this.f70954f = 28;
            this.f70952d = "1805";
            this.f70953e = "CannotConnectToHostException";
        } else if ("协议解析错误 - ProtocolException".equals(str)) {
            this.f70954f = 29;
            this.f70952d = "1801";
            this.f70953e = "ProtocolException";
        } else if ("http连接失败 - ConnectionException".equals(str)) {
            this.f70954f = 30;
            this.f70952d = "1806";
            this.f70953e = "ConnectionException";
        } else if ("服务QPS超限".equalsIgnoreCase(str)) {
            this.f70954f = 30;
            this.f70952d = "2001";
            this.f70953e = "ConnectionException";
        } else if ("未知的错误".equals(str)) {
            this.f70954f = 31;
        } else if ("key鉴权失败".equals(str)) {
            this.f70954f = 32;
        } else if ("requeust is null".equals(str)) {
            this.f70954f = 1;
        } else if ("request url is empty".equals(str)) {
            this.f70954f = 2;
        } else if ("response is null".equals(str)) {
            this.f70954f = 3;
        } else if ("thread pool has exception".equals(str)) {
            this.f70954f = 4;
        } else if ("sdk name is invalid".equals(str)) {
            this.f70954f = 5;
        } else if ("sdk info is null".equals(str)) {
            this.f70954f = 6;
        } else if ("sdk packages is null".equals(str)) {
            this.f70954f = 7;
        } else if ("线程池为空".equals(str)) {
            this.f70954f = 8;
        } else if ("获取对象错误".equals(str)) {
            this.f70954f = 101;
        } else if ("DNS解析失败".equals(str)) {
            this.f70954f = 3;
        } else {
            this.f70954f = -1;
        }
        if ("IO 操作异常 - IOException".equals(str)) {
            this.f70955g = 7;
            return;
        }
        if ("socket 连接异常 - SocketException".equals(str)) {
            this.f70955g = 6;
            return;
        }
        if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.f70955g = 2;
            return;
        }
        if (!"未知主机 - UnKnowHostException".equals(str)) {
            if ("http连接失败 - ConnectionException".equals(str)) {
                this.f70955g = 6;
                return;
            } else if (!"未知的错误".equals(str) && "DNS解析失败".equals(str)) {
                this.f70955g = 3;
                return;
            }
        }
        this.f70955g = 9;
    }

    public final String a() {
        return this.f70949a;
    }

    public final void b(String str) {
        this.f70957i = str;
    }

    public final void c(Map<String, List<String>> map) {
        this.f70958j = map;
    }

    public final String d() {
        return this.f70952d;
    }

    public final String e() {
        return this.f70953e;
    }

    public final String f() {
        return this.f70950b;
    }

    public final String g() {
        return this.f70951c;
    }

    public final int h() {
        return this.f70954f;
    }

    public final int i() {
        return this.f70955g;
    }

    public final int j() {
        this.f70955g = 10;
        return 10;
    }

    public final boolean k() {
        return this.f70956h;
    }

    public final void l() {
        this.f70956h = true;
    }

    public bh(String str, String str2, String str3) {
        this(str);
        this.f70950b = str2;
        this.f70951c = str3;
    }
}