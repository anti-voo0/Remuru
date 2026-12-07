package org.java_websocket_new.framing;

import org.java_websocket_new.exceptions.InvalidDataException;
import org.java_websocket_new.exceptions.InvalidFrameException;

/* JADX INFO: compiled from: CloseFrame.java */
/* JADX INFO: loaded from: classes7.dex */
public interface a extends d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int f116605a = 1000;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final int f116606b = 1001;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f116607c = 1002;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f116608d = 1003;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final int f116609e = 1005;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final int f116610f = 1006;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final int f116611g = 1007;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final int f116612h = 1008;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f116613i = 1009;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f116614j = 1010;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f116615k = 1011;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final int f116616l = 1015;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final int f116617m = -1;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int f116618n = -2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f116619o = -3;

    String a() throws InvalidDataException;

    int f() throws InvalidFrameException;
}