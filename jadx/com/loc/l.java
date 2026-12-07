package com.loc;

import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: AMapCoreException.java */
/* JADX INFO: loaded from: classes5.dex */
public final class l extends Exception {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f92627a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f92628b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f92629c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f92630d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private String f92631e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f92632f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f92633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private volatile boolean f92634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f92635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private Map<String, List<String>> f92636j;

    /* JADX WARN: Removed duplicated region for block: B:80:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0190  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l(String str) {
        int i10;
        String str2;
        String str3;
        super(str);
        this.f92627a = "未知的错误";
        this.f92628b = "";
        this.f92629c = "";
        this.f92630d = "1900";
        this.f92631e = "UnknownError";
        this.f92632f = -1;
        this.f92633g = -1;
        this.f92634h = false;
        this.f92627a = str;
        if ("IO 操作异常 - IOException".equals(str)) {
            this.f92632f = 21;
            this.f92630d = "1902";
            str3 = "IOException";
        } else {
            if ("socket 连接异常 - SocketException".equals(str)) {
                i10 = 22;
            } else if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
                this.f92632f = 23;
                this.f92630d = "1802";
                str3 = "SocketTimeoutException";
            } else if ("无效的参数 - IllegalArgumentException".equals(str)) {
                this.f92632f = 24;
                this.f92630d = "1901";
                str3 = "IllegalArgumentException";
            } else if ("空指针异常 - NullPointException".equals(str)) {
                this.f92632f = 25;
                this.f92630d = "1903";
                str3 = "NullPointException";
            } else if ("url异常 - MalformedURLException".equals(str)) {
                this.f92632f = 26;
                this.f92630d = "1803";
                str3 = "MalformedURLException";
            } else if ("未知主机 - UnKnowHostException".equals(str)) {
                this.f92632f = 27;
                this.f92630d = "1804";
                str3 = "UnknownHostException";
            } else if ("服务器连接失败 - UnknownServiceException".equals(str)) {
                this.f92632f = 28;
                this.f92630d = "1805";
                str3 = "CannotConnectToHostException";
            } else if ("协议解析错误 - ProtocolException".equals(str)) {
                this.f92632f = 29;
                this.f92630d = "1801";
                str3 = "ProtocolException";
            } else {
                if ("http连接失败 - ConnectionException".equals(str)) {
                    this.f92632f = 30;
                    str2 = "1806";
                } else if ("服务QPS超限".equalsIgnoreCase(str)) {
                    this.f92632f = 30;
                    str2 = "2001";
                } else if ("未知的错误".equals(str)) {
                    i10 = 31;
                } else if ("key鉴权失败".equals(str)) {
                    i10 = 32;
                } else if ("限制访问的接口".equals(str)) {
                    i10 = 33;
                } else {
                    if (!"requeust is null".equals(str)) {
                        if ("request url is empty".equals(str)) {
                            this.f92632f = 2;
                        } else if ("response is null".equals(str)) {
                            this.f92632f = 3;
                        } else if ("thread pool has exception".equals(str)) {
                            i10 = 4;
                        } else if ("sdk name is invalid".equals(str)) {
                            i10 = 5;
                        } else if ("sdk info is null".equals(str)) {
                            this.f92632f = 6;
                        } else if ("sdk packages is null".equals(str)) {
                            this.f92632f = 7;
                        } else if ("线程池为空".equals(str)) {
                            i10 = 8;
                        } else if ("获取对象错误".equals(str)) {
                            i10 = 101;
                        } else {
                            if (!"DNS解析失败".equals(str)) {
                                i10 = -1;
                            }
                            this.f92632f = 3;
                        }
                        if (!"IO 操作异常 - IOException".equals(str)) {
                            this.f92633g = 7;
                            return;
                        }
                        if ("socket 连接异常 - SocketException".equals(str)) {
                            this.f92633g = 6;
                            return;
                        }
                        if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
                            this.f92633g = 2;
                            return;
                        }
                        if (!"未知主机 - UnKnowHostException".equals(str)) {
                            if ("http连接失败 - ConnectionException".equals(str)) {
                                this.f92633g = 6;
                                return;
                            } else if (!"未知的错误".equals(str) && "DNS解析失败".equals(str)) {
                                this.f92633g = 3;
                                return;
                            }
                        }
                        this.f92633g = 9;
                        return;
                    }
                    i10 = 1;
                }
                this.f92630d = str2;
                this.f92631e = "ConnectionException";
                if (!"IO 操作异常 - IOException".equals(str)) {
                }
            }
            this.f92632f = i10;
            if (!"IO 操作异常 - IOException".equals(str)) {
            }
        }
        this.f92631e = str3;
        if (!"IO 操作异常 - IOException".equals(str)) {
        }
    }

    public final String a() {
        return this.f92627a;
    }

    public final String b() {
        return this.f92630d;
    }

    public final String c() {
        return this.f92631e;
    }

    public final String d() {
        return this.f92628b;
    }

    public final String e() {
        return this.f92629c;
    }

    public final int f() {
        return this.f92632f;
    }

    public final int g() {
        return this.f92633g;
    }

    public final int h() {
        this.f92633g = 10;
        return 10;
    }

    public final boolean i() {
        return this.f92634h;
    }

    public final void j() {
        this.f92634h = true;
    }

    public l(String str, String str2, String str3) {
        this(str);
        this.f92628b = str2;
        this.f92629c = str3;
    }

    public final void a(String str) {
        this.f92635i = str;
    }

    public final void a(Map<String, List<String>> map) {
        this.f92636j = map;
    }
}