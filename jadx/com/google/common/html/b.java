package com.google.common.html;

import com.google.common.escape.h;
import com.google.common.escape.i;
import kotlin.text.Typography;

/* JADX INFO: compiled from: HtmlEscapers.java */
/* JADX INFO: loaded from: classes4.dex */
@a
@com.google.common.annotations.b
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final h f84144a;

    static {
        i.b bVarA = i.a();
        bVarA.b('\"', "&quot;");
        bVarA.b('\'', "&#39;");
        bVarA.b(Typography.f108789d, "&amp;");
        bVarA.b(Typography.f108790e, "&lt;");
        bVarA.b(Typography.f108791f, "&gt;");
        f84144a = bVarA.c();
    }

    private b() {
    }

    public static h a() {
        return f84144a;
    }
}