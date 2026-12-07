package org.apache.commons.io.input;

import java.io.IOException;

/* JADX INFO: loaded from: classes7.dex */
public class XmlStreamReaderException extends IOException {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final long f116139f = 1;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f116140a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f116141b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f116142c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String f116143d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f116144e;

    public XmlStreamReaderException(String str, String str2, String str3, String str4) {
        this(str, null, null, str2, str3, str4);
    }

    public String a() {
        return this.f116140a;
    }

    public String b() {
        return this.f116144e;
    }

    public String c() {
        return this.f116143d;
    }

    public String d() {
        return this.f116142c;
    }

    public String e() {
        return this.f116141b;
    }

    public XmlStreamReaderException(String str, String str2, String str3, String str4, String str5, String str6) {
        super(str);
        this.f116143d = str2;
        this.f116144e = str3;
        this.f116140a = str4;
        this.f116141b = str5;
        this.f116142c = str6;
    }
}