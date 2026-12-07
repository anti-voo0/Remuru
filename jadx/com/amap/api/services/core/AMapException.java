package com.amap.api.services.core;

/* JADX INFO: loaded from: classes3.dex */
public class AMapException extends Exception {
    public static final int A3 = 2100;
    public static final int B3 = 2101;
    public static final int C3 = 2200;
    public static final int D3 = 2201;
    public static final int E3 = 2202;
    public static final int F3 = 2203;
    public static final int G3 = 2204;
    public static final int H3 = 3000;
    public static final int I3 = 3001;
    public static final int J3 = 3002;
    public static final int K3 = 3003;
    public static final int L3 = 4000;
    public static final int M2 = 1001;
    public static final int M3 = 4001;
    public static final int N2 = 1002;
    public static final int N3 = 4002;
    public static final int O2 = 1003;
    public static final int O3 = 2;
    public static final int P2 = 1004;
    public static final int P3 = 1;
    public static final int Q2 = 1005;
    public static final int Q3 = 0;
    public static final int R2 = 1006;
    public static final int R3 = 4;
    public static final int S2 = 1007;
    public static final int T2 = 1008;
    public static final int U2 = 1009;
    public static final int V2 = 1010;
    public static final int W2 = 1011;
    public static final int X2 = 1012;
    public static final int Y2 = 1013;
    public static final int Z2 = 1100;

    /* JADX INFO: renamed from: a3, reason: collision with root package name */
    public static final int f71863a3 = 1101;

    /* JADX INFO: renamed from: b3, reason: collision with root package name */
    public static final int f71864b3 = 1102;

    /* JADX INFO: renamed from: c3, reason: collision with root package name */
    public static final int f71865c3 = 1103;

    /* JADX INFO: renamed from: d3, reason: collision with root package name */
    public static final int f71866d3 = 1200;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f71867e = 1000;

    /* JADX INFO: renamed from: e3, reason: collision with root package name */
    public static final int f71868e3 = 1201;

    /* JADX INFO: renamed from: f3, reason: collision with root package name */
    public static final int f71870f3 = 1202;

    /* JADX INFO: renamed from: g3, reason: collision with root package name */
    public static final int f71872g3 = 1203;

    /* JADX INFO: renamed from: h3, reason: collision with root package name */
    public static final int f71874h3 = 1800;

    /* JADX INFO: renamed from: i3, reason: collision with root package name */
    public static final int f71876i3 = 1801;

    /* JADX INFO: renamed from: j3, reason: collision with root package name */
    public static final int f71878j3 = 1802;

    /* JADX INFO: renamed from: k3, reason: collision with root package name */
    public static final int f71880k3 = 1803;

    /* JADX INFO: renamed from: l3, reason: collision with root package name */
    public static final int f71882l3 = 1804;

    /* JADX INFO: renamed from: m3, reason: collision with root package name */
    public static final int f71884m3 = 1806;

    /* JADX INFO: renamed from: n3, reason: collision with root package name */
    public static final int f71886n3 = 1809;

    /* JADX INFO: renamed from: o3, reason: collision with root package name */
    public static final int f71888o3 = 1810;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    public static final int f71893p3 = 1811;

    /* JADX INFO: renamed from: q3, reason: collision with root package name */
    public static final int f71895q3 = 1812;

    /* JADX INFO: renamed from: r3, reason: collision with root package name */
    public static final int f71897r3 = 1813;

    /* JADX INFO: renamed from: s3, reason: collision with root package name */
    public static final int f71899s3 = 1900;

    /* JADX INFO: renamed from: t3, reason: collision with root package name */
    public static final int f71901t3 = 1901;

    /* JADX INFO: renamed from: u3, reason: collision with root package name */
    public static final int f71903u3 = 1902;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    public static final int f71905v3 = 1903;

    /* JADX INFO: renamed from: w3, reason: collision with root package name */
    public static final int f71908w3 = 2000;

    /* JADX INFO: renamed from: x3, reason: collision with root package name */
    public static final int f71911x3 = 2001;

    /* JADX INFO: renamed from: y3, reason: collision with root package name */
    public static final int f71914y3 = 2002;

    /* JADX INFO: renamed from: z3, reason: collision with root package name */
    public static final int f71917z3 = 2003;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int f71918a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f71919b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f71920c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f71921d;
    public static final String Q1 = "App key未开通“附近”功能,请注册附近KEY";
    public static final String I2 = "避让区域点个数超限";
    public static final String E2 = "短串分享认证失败";
    public static final String A2 = "规划点（包括起点、终点、途经点）不在中国陆地范围内";

    /* JADX INFO: renamed from: w2, reason: collision with root package name */
    public static final String f71907w2 = "USERID非法";
    public static final String J2 = "关键字过长";
    public static final String F2 = "途经点个数超限";
    public static final String B2 = "规划点（起点、终点、途经点）附近搜不到路";

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    public static final String f71910x2 = "NearbyInfo对象为空";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final String f71890p0 = "key对应的tableID不存在";
    public static final String A = "协议解析错误 - ProtocolException";

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    public static final String f71891p1 = "找不到对应的userid信息,请检查您提供的userid是否存在";
    public static final String B = "socket 连接超时 - SocketTimeoutException";

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    public static final String f71892p2 = "已开启自动上传";
    public static final String C = "url异常 - MalformedURLException";
    public static final String D = "未知主机 - UnKnowHostException";
    public static final String E = "http或socket连接失败 - ConnectionException";
    public static final String F = "未知错误";
    public static final String G = "CLIENT_UNKNOWN_ERROR";
    public static final String K2 = "短串请求失败";
    public static final String H = "无效的参数 - IllegalArgumentException";
    public static final String I = "IO 操作异常 - IOException";
    public static final String G2 = "避让区域个数超限";
    public static final String L = "空指针异常 - NullPointException";
    public static final String M = "没有对应的错误";
    public static final String C2 = "路线计算失败，通常是由于道路连通关系导致";
    public static final String Q = "AMAP_CLIENT_ERRORCODE_MISSSING";
    public static final String X = "tableID格式不正确不存在";
    public static final String Y = "ID不存在";

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    public static final String f71913y2 = "两次单次上传的间隔低于7秒";
    public static final String Z = "服务器维护中";
    public static final String L2 = "用户签名未通过";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f71869f = "用户签名未通过";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f71871g = "用户key不正确或过期";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f71873h = "请求服务不存在";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f71875i = "访问已超出日访问量";
    public static final String H2 = "避让区域大小超限";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f71877j = "用户访问过于频繁";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f71879k = "用户IP无效";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f71881l = "用户域名无效";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f71883m = "用户MD5安全码未通过";
    public static final String D2 = "起点终点距离过长";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f71885n = "请求key与绑定平台不符";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f71887o = "IP访问超限";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f71889p = "服务不支持https请求";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f71894q = "权限不足，服务请求被拒绝";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f71896r = "开发者删除了key，key被删除后无法正常使用";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f71898s = "请求服务响应错误";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f71900t = "引擎返回数据异常";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f71902u = "服务端请求链接超时";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f71904v = "读取服务结果超时";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f71906w = "请求参数非法";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f71909x = "缺少必填参数";

    /* JADX INFO: renamed from: z2, reason: collision with root package name */
    public static final String f71916z2 = "Point为空，或与前次上传的相同";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f71912y = "请求协议非法";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f71915z = "其他未知错误";

    public AMapException(String str) {
        super(str);
        this.f71919b = null;
        this.f71921d = 1000;
        this.f71920c = str;
        this.f71918a = 0;
        a(str);
    }

    private void a(String str) {
        if ("用户签名未通过".equals(str)) {
            this.f71921d = 1001;
            return;
        }
        if ("用户key不正确或过期".equals(str)) {
            this.f71921d = 1002;
            return;
        }
        if ("请求服务不存在".equals(str)) {
            this.f71921d = 1003;
            return;
        }
        if ("访问已超出日访问量".equals(str)) {
            this.f71921d = 1004;
            return;
        }
        if ("用户访问过于频繁".equals(str)) {
            this.f71921d = 1005;
            return;
        }
        if ("用户IP无效".equals(str)) {
            this.f71921d = 1006;
            return;
        }
        if ("用户域名无效".equals(str)) {
            this.f71921d = 1007;
            return;
        }
        if ("用户MD5安全码未通过".equals(str)) {
            this.f71921d = 1008;
            return;
        }
        if ("请求key与绑定平台不符".equals(str)) {
            this.f71921d = 1009;
            return;
        }
        if ("IP访问超限".equals(str)) {
            this.f71921d = 1010;
            return;
        }
        if ("服务不支持https请求".equals(str)) {
            this.f71921d = 1011;
            return;
        }
        if ("权限不足，服务请求被拒绝".equals(str)) {
            this.f71921d = 1012;
            return;
        }
        if ("开发者删除了key，key被删除后无法正常使用".equals(str)) {
            this.f71921d = 1013;
            return;
        }
        if ("请求服务响应错误".equals(str)) {
            this.f71921d = Z2;
            return;
        }
        if ("引擎返回数据异常".equals(str)) {
            this.f71921d = f71863a3;
            return;
        }
        if ("服务端请求链接超时".equals(str)) {
            this.f71921d = f71864b3;
            return;
        }
        if ("读取服务结果超时".equals(str)) {
            this.f71921d = f71865c3;
            return;
        }
        if ("请求参数非法".equals(str)) {
            this.f71921d = 1200;
            return;
        }
        if ("缺少必填参数".equals(str)) {
            this.f71921d = f71868e3;
            return;
        }
        if ("请求协议非法".equals(str)) {
            this.f71921d = f71870f3;
            return;
        }
        if ("其他未知错误".equals(str)) {
            this.f71921d = f71872g3;
            return;
        }
        if ("协议解析错误 - ProtocolException".equals(str)) {
            this.f71921d = f71876i3;
            return;
        }
        if ("socket 连接超时 - SocketTimeoutException".equals(str)) {
            this.f71921d = f71878j3;
            return;
        }
        if ("url异常 - MalformedURLException".equals(str)) {
            this.f71921d = f71880k3;
            return;
        }
        if ("未知主机 - UnKnowHostException".equals(str)) {
            this.f71921d = f71882l3;
            return;
        }
        if ("无效的参数 - IllegalArgumentException".equals(str)) {
            this.f71921d = f71901t3;
            return;
        }
        if ("http或socket连接失败 - ConnectionException".equals(str)) {
            this.f71921d = f71884m3;
            return;
        }
        if ("IO 操作异常 - IOException".equals(str)) {
            this.f71921d = f71903u3;
            return;
        }
        if ("空指针异常 - NullPointException".equals(str)) {
            this.f71921d = f71905v3;
            return;
        }
        if ("tableID格式不正确不存在".equals(str)) {
            this.f71921d = 2000;
            return;
        }
        if ("ID不存在".equals(str)) {
            this.f71921d = 2001;
            return;
        }
        if ("服务器维护中".equals(str)) {
            this.f71921d = 2002;
            return;
        }
        if ("key对应的tableID不存在".equals(str)) {
            this.f71921d = 2003;
            return;
        }
        if ("找不到对应的userid信息,请检查您提供的userid是否存在".equals(str)) {
            this.f71921d = A3;
            return;
        }
        if ("App key未开通“附近”功能,请注册附近KEY".equals(str)) {
            this.f71921d = B3;
            return;
        }
        if ("规划点（包括起点、终点、途经点）不在中国陆地范围内".equals(str)) {
            this.f71921d = 3000;
            return;
        }
        if ("规划点（起点、终点、途经点）附近搜不到路".equals(str)) {
            this.f71921d = 3001;
            return;
        }
        if ("路线计算失败，通常是由于道路连通关系导致".equals(str)) {
            this.f71921d = 3002;
            return;
        }
        if ("起点终点距离过长".equals(str)) {
            this.f71921d = 3003;
            return;
        }
        if ("已开启自动上传".equals(str)) {
            this.f71921d = C3;
            return;
        }
        if ("USERID非法".equals(str)) {
            this.f71921d = D3;
            return;
        }
        if ("NearbyInfo对象为空".equals(str)) {
            this.f71921d = E3;
            return;
        }
        if ("两次单次上传的间隔低于7秒".equals(str)) {
            this.f71921d = F3;
            return;
        }
        if ("Point为空，或与前次上传的相同".equals(str)) {
            this.f71921d = G3;
            return;
        }
        if ("短串分享认证失败".equals(str)) {
            this.f71921d = L3;
            return;
        }
        if ("短串请求失败".equals(str)) {
            this.f71921d = 4001;
            return;
        }
        if ("用户签名未通过".equals(str)) {
            this.f71921d = 4002;
            return;
        }
        if ("未知错误".equals(str)) {
            this.f71921d = f71899s3;
            this.f71919b = "CLIENT_UNKNOWN_ERROR";
            return;
        }
        if ("避让区域点个数超限".equals(str)) {
            this.f71921d = f71895q3;
            return;
        }
        if ("关键字过长".equals(str)) {
            this.f71921d = f71897r3;
            return;
        }
        if ("避让区域大小超限".equals(str)) {
            this.f71921d = f71893p3;
            return;
        }
        if ("避让区域个数超限".equals(str)) {
            this.f71921d = f71888o3;
        } else if ("途经点个数超限".equals(str)) {
            this.f71921d = f71886n3;
        } else {
            this.f71921d = f71874h3;
            this.f71919b = "AMAP_CLIENT_ERRORCODE_MISSSING";
        }
    }

    public int b() {
        return this.f71921d;
    }

    public int c() {
        return this.f71918a;
    }

    public String d() {
        return this.f71920c;
    }

    public String e() {
        return this.f71919b;
    }

    public AMapException(String str, int i10, String str2) {
        super(str);
        this.f71921d = 1000;
        this.f71920c = str;
        this.f71918a = i10;
        this.f71919b = str2;
        a(str);
    }

    public AMapException(String str, int i10, String str2, int i11) {
        this(str);
        this.f71920c = str;
        this.f71918a = i10;
        this.f71919b = str2;
        this.f71921d = i11;
    }

    public AMapException() {
        this.f71918a = 0;
        this.f71919b = null;
        this.f71920c = "";
        this.f71921d = 1000;
    }
}