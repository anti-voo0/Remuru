package com.google.common.xml;

import com.google.common.escape.h;
import com.google.common.escape.i;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import kotlin.text.Typography;
import okio.h1;

/* JADX INFO: compiled from: XmlEscapers.java */
/* JADX INFO: loaded from: classes4.dex */
@a
@com.google.common.annotations.b
public class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final char f85202a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final char f85203b = 31;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final h f85204c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final h f85205d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final h f85206e;

    static {
        i.b bVarA = i.a();
        bVarA.d((char) 0, h1.f115765b);
        bVarA.e("�");
        for (char c10 = 0; c10 <= 31; c10 = (char) (c10 + 1)) {
            if (c10 != '\t' && c10 != '\n' && c10 != '\r') {
                bVarA.b(c10, "�");
            }
        }
        bVarA.b(Typography.f108789d, "&amp;");
        bVarA.b(Typography.f108790e, "&lt;");
        bVarA.b(Typography.f108791f, "&gt;");
        f85205d = bVarA.c();
        bVarA.b('\'', "&apos;");
        bVarA.b('\"', "&quot;");
        f85204c = bVarA.c();
        bVarA.b('\t', "&#x9;");
        bVarA.b('\n', "&#xA;");
        bVarA.b(StringUtil.CARRIAGE_RETURN, "&#xD;");
        f85206e = bVarA.c();
    }

    private c() {
    }

    public static h a() {
        return f85206e;
    }

    public static h b() {
        return f85205d;
    }
}