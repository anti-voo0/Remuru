package com.qiniu.android.collect;

import com.qiniu.android.http.e;
import java.util.HashMap;
import org.json.JSONObject;

/* JADX INFO: compiled from: ReportItem.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private HashMap<String, Object> f93480a = new HashMap<>();

    /* JADX INFO: renamed from: n0, reason: collision with root package name */
    public static final String f93455n0 = "sdk_version";

    /* JADX INFO: renamed from: j0, reason: collision with root package name */
    public static final String f93447j0 = "client_time";
    public static final String I0 = "sdk_version";

    /* JADX INFO: renamed from: f0, reason: collision with root package name */
    public static final String f93439f0 = "file_size";
    public static final String E0 = "error_description";

    /* JADX INFO: renamed from: b0, reason: collision with root package name */
    public static final String f93431b0 = "current_region_id";
    public static final String A0 = "file_size";

    /* JADX INFO: renamed from: w0, reason: collision with root package name */
    public static final String f93473w0 = "total_elapsed_time";

    /* JADX INFO: renamed from: s0, reason: collision with root package name */
    public static final String f93465s0 = "up_time";

    /* JADX INFO: renamed from: o0, reason: collision with root package name */
    public static final String f93457o0 = "perceptive_speed";

    /* JADX INFO: renamed from: k0, reason: collision with root package name */
    public static final String f93449k0 = "os_name";
    public static final String J0 = "perceptive_speed";

    /* JADX INFO: renamed from: g0, reason: collision with root package name */
    public static final String f93441g0 = "pid";
    public static final String F0 = "os_name";

    /* JADX INFO: renamed from: c0, reason: collision with root package name */
    public static final String f93433c0 = "total_elapsed_time";
    public static final String B0 = "bytes_sent";

    /* JADX INFO: renamed from: x0, reason: collision with root package name */
    public static final String f93475x0 = "uc_query_elapsed_time";

    /* JADX INFO: renamed from: t0, reason: collision with root package name */
    public static final String f93467t0 = "result";

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    public static final String f93459p0 = "hijacking";
    public static final String A = "target_region_id";
    public static final String B = "current_region_id";
    public static final String C = "error_type";
    public static final String D = "error_description";

    /* JADX INFO: renamed from: l0, reason: collision with root package name */
    public static final String f93451l0 = "os_version";
    public static final String E = "up_type";
    public static final String K0 = "hijacking";
    public static final String F = "os_name";
    public static final String G = "os_version";
    public static final String H = "sdk_name";

    /* JADX INFO: renamed from: h0, reason: collision with root package name */
    public static final String f93443h0 = "tid";
    public static final String G0 = "os_version";
    public static final String I = "sdk_version";
    public static final String J = "client_time";
    public static final String K = "http_client";
    public static final String L = "http_client_version";

    /* JADX INFO: renamed from: d0, reason: collision with root package name */
    public static final String f93435d0 = "bytes_sent";
    public static final String C0 = "cloud_type";
    public static final String M = "network_type";
    public static final String N = "signal_strength";
    public static final String O = "prefetched_dns_source";
    public static final String P = "dns_source";
    public static final String Q = "dns_error_message";
    public static final String R = "hijacking";
    public static final String S = "prefetched_before";
    public static final String T = "prefetched_error_message";
    public static final String U = "network_measuring";
    public static final String V = "perceptive_speed";
    public static final String W = "log_type";

    /* JADX INFO: renamed from: y0, reason: collision with root package name */
    public static final String f93477y0 = "requests_count";
    public static final String X = "up_time";
    public static final String Y = "target_bucket";
    public static final String Z = "target_key";

    /* JADX INFO: renamed from: u0, reason: collision with root package name */
    public static final String f93469u0 = "target_bucket";

    /* JADX INFO: renamed from: q0, reason: collision with root package name */
    public static final String f93461q0 = "log_type";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final String f93430b = "request";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final String f93432c = "block";

    /* JADX INFO: renamed from: m0, reason: collision with root package name */
    public static final String f93453m0 = "sdk_name";

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final String f93434d = "quality";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final String f93436e = "log_type";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final String f93438f = "up_time";

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final String f93440g = "status_code";

    /* JADX INFO: renamed from: i0, reason: collision with root package name */
    public static final String f93445i0 = "up_api_version";
    public static final String H0 = "sdk_name";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final String f93442h = "req_id";

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final String f93444i = "host";

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final String f93446j = "http_version";

    /* JADX INFO: renamed from: e0, reason: collision with root package name */
    public static final String f93437e0 = "recovered_from";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final String f93448k = "remote_ip";
    public static final String D0 = "error_type";

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final String f93450l = "port";

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final String f93452m = "target_bucket";

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final String f93454n = "target_key";

    /* JADX INFO: renamed from: a0, reason: collision with root package name */
    public static final String f93429a0 = "target_region_id";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f93456o = "total_elapsed_time";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f93458p = "dns_elapsed_time";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f93460q = "connect_elapsed_time";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final String f93462r = "tls_connect_elapsed_time";

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final String f93464s = "request_elapsed_time";

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final String f93466t = "wait_elapsed_time";

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final String f93468u = "response_elapsed_time";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final String f93470v = "file_offset";

    /* JADX INFO: renamed from: z0, reason: collision with root package name */
    public static final String f93479z0 = "regions_count";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final String f93472w = "bytes_sent";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final String f93474x = "bytes_total";

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final String f93476y = "pid";

    /* JADX INFO: renamed from: v0, reason: collision with root package name */
    public static final String f93471v0 = "target_key";

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f93478z = "tid";

    /* JADX INFO: renamed from: r0, reason: collision with root package name */
    public static final String f93463r0 = "up_type";

    public static String a(e eVar) {
        if (eVar == null) {
            return "unknown_error";
        }
        int i10 = eVar.f93757a;
        String str = (i10 <= 199 || i10 >= 300) ? (i10 <= 399 || !(i10 < 500 || i10 == 573 || i10 == 579 || i10 == 608 || i10 == 612 || i10 == 614 || i10 == 630 || i10 == 631 || i10 == 701)) ? i10 == -6 ? "zero_size_file" : i10 == -3 ? "invalid_file" : (i10 == -5 || i10 == -4) ? "invalid_args" : null : "bad_request" : "ok";
        return str == null ? c(eVar) : str;
    }

    public static String c(e eVar) {
        if (eVar == null) {
            return "unknown_error";
        }
        int i10 = eVar.f93757a;
        if (i10 <= 199 || i10 >= 300) {
            return i10 > 299 ? "response_error" : i10 == -1 ? "network_error" : i10 == -1001 ? "timeout" : i10 == -1003 ? "unknown_host" : i10 == -1004 ? "cannot_connect_to_host" : i10 == -1005 ? "transmission_error" : i10 == -1200 ? "ssl_error" : i10 == -1015 ? "parse_error" : i10 == -8 ? "malicious_response" : i10 == -2 ? "user_canceled" : i10 == -7 ? "local_io_error" : i10 == 100 ? "protocol_error" : i10 == -1009 ? "network_slow" : "unknown_error";
        }
        return null;
    }

    public static String d(e eVar) {
        if (eVar == null) {
            return null;
        }
        return android.support.v4.media.b.a(new StringBuilder(), eVar.f93757a, "");
    }

    public void b(String str) {
        if (str == null) {
            return;
        }
        this.f93480a.remove(str);
    }

    public void e(Object obj, String str) {
        if (str == null || obj == null) {
            return;
        }
        if (obj instanceof String) {
            String str2 = (String) obj;
            if (str2.length() > 1024) {
                obj = str2.substring(0, 1024);
            }
        }
        this.f93480a.put(str, obj);
    }

    public String f() {
        HashMap<String, Object> map = this.f93480a;
        return (map == null || map.size() == 0) ? "{}" : new JSONObject(this.f93480a).toString();
    }
}