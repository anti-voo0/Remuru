package androidx.activity.result;

import androidx.activity.result.o;
import androidx.annotation.g0;
import androidx.annotation.x0;
import b.b;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickVisualMediaRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a5\u0010\r\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000e\u001a=\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u0011\u0010\u0012\u001aA\u0010\u0015\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001aI\u0010\u0017\u001a\u00020\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lb/b$j$h;", "mediaType", "Landroidx/activity/result/o;", "d", "(Lb/b$j$h;)Landroidx/activity/result/o;", "", "maxItems", "e", "(Lb/b$j$h;I)Landroidx/activity/result/o;", "", "isOrderedSelection", "Lb/b$j$b;", "defaultTab", "f", "(Lb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;", "", "accentColor", "a", "(JLb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;", "Lb/b$j$e;", "mediaCapabilitiesForTranscoding", "c", "(Lb/b$j$e;Lb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;", "b", "(Lb/b$j$e;JLb/b$j$h;IZLb/b$j$b;)Landroidx/activity/result/o;", "activity"}, k = 2, mv = {2, 0, 0}, xi = 48)
public final class p {
    @qd.l
    public static final o a(long j10, @qd.l b.j.h mediaType, @g0(from = 2) int i10, boolean z10, @qd.l b.j.AbstractC0672b defaultTab) {
        Intrinsics.p(mediaType, "mediaType");
        Intrinsics.p(defaultTab, "defaultTab");
        o.a aVar = new o.a();
        aVar.f(mediaType);
        aVar.d(i10);
        aVar.g(z10);
        aVar.c(defaultTab);
        aVar.b(j10);
        return aVar.a();
    }

    @qd.l
    @x0(33)
    public static final o b(@qd.m b.j.e eVar, long j10, @qd.l b.j.h mediaType, @g0(from = 2) int i10, boolean z10, @qd.l b.j.AbstractC0672b defaultTab) {
        Intrinsics.p(mediaType, "mediaType");
        Intrinsics.p(defaultTab, "defaultTab");
        o.a aVar = new o.a();
        aVar.f(mediaType);
        aVar.d(i10);
        aVar.g(z10);
        aVar.c(defaultTab);
        aVar.b(j10);
        aVar.e(eVar);
        return aVar.a();
    }

    @qd.l
    @x0(33)
    public static final o c(@qd.m b.j.e eVar, @qd.l b.j.h mediaType, @g0(from = 2) int i10, boolean z10, @qd.l b.j.AbstractC0672b defaultTab) {
        Intrinsics.p(mediaType, "mediaType");
        Intrinsics.p(defaultTab, "defaultTab");
        o.a aVar = new o.a();
        aVar.f(mediaType);
        aVar.d(i10);
        aVar.g(z10);
        aVar.c(defaultTab);
        aVar.e(eVar);
        return aVar.a();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by PickVisualMediaRequest that takes an optional maxItems")
    public static final /* synthetic */ o d(b.j.h mediaType) {
        Intrinsics.p(mediaType, "mediaType");
        o.a aVar = new o.a();
        aVar.f(mediaType);
        return aVar.a();
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Superseded by PickVisualMediaRequest that take optional isOrderedSelection and defaultTab")
    public static final /* synthetic */ o e(b.j.h mediaType, @g0(from = 2) int i10) {
        Intrinsics.p(mediaType, "mediaType");
        o.a aVar = new o.a();
        aVar.f(mediaType);
        aVar.d(i10);
        return aVar.a();
    }

    @qd.l
    public static final o f(@qd.l b.j.h mediaType, @g0(from = 2) int i10, boolean z10, @qd.l b.j.AbstractC0672b defaultTab) {
        Intrinsics.p(mediaType, "mediaType");
        Intrinsics.p(defaultTab, "defaultTab");
        o.a aVar = new o.a();
        aVar.f(mediaType);
        aVar.d(i10);
        aVar.g(z10);
        aVar.c(defaultTab);
        return aVar.a();
    }

    public static /* synthetic */ o g(long j10, b.j.h hVar, int i10, boolean z10, b.j.AbstractC0672b abstractC0672b, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            hVar = b.j.c.f66020a;
        }
        b.j.h hVar2 = hVar;
        if ((i11 & 4) != 0) {
            i10 = b.i.f66006b.a();
        }
        int i12 = i10;
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 16) != 0) {
            abstractC0672b = b.j.AbstractC0672b.C0673b.f66018a;
        }
        return a(j10, hVar2, i12, z11, abstractC0672b);
    }

    public static /* synthetic */ o h(b.j.e eVar, long j10, b.j.h hVar, int i10, boolean z10, b.j.AbstractC0672b abstractC0672b, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            hVar = b.j.c.f66020a;
        }
        b.j.h hVar2 = hVar;
        if ((i11 & 8) != 0) {
            i10 = b.i.f66006b.a();
        }
        int i12 = i10;
        if ((i11 & 16) != 0) {
            z10 = false;
        }
        boolean z11 = z10;
        if ((i11 & 32) != 0) {
            abstractC0672b = b.j.AbstractC0672b.C0673b.f66018a;
        }
        return b(eVar, j10, hVar2, i12, z11, abstractC0672b);
    }

    public static /* synthetic */ o i(b.j.e eVar, b.j.h hVar, int i10, boolean z10, b.j.AbstractC0672b abstractC0672b, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            hVar = b.j.c.f66020a;
        }
        if ((i11 & 4) != 0) {
            i10 = b.i.f66006b.a();
        }
        if ((i11 & 8) != 0) {
            z10 = false;
        }
        if ((i11 & 16) != 0) {
            abstractC0672b = b.j.AbstractC0672b.C0673b.f66018a;
        }
        return c(eVar, hVar, i10, z10, abstractC0672b);
    }

    public static /* synthetic */ o j(b.j.h hVar, int i10, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hVar = b.j.c.f66020a;
        }
        if ((i11 & 2) != 0) {
            i10 = b.i.f66006b.a();
        }
        return e(hVar, i10);
    }

    public static /* synthetic */ o k(b.j.h hVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            hVar = b.j.c.f66020a;
        }
        return d(hVar);
    }

    public static /* synthetic */ o l(b.j.h hVar, int i10, boolean z10, b.j.AbstractC0672b abstractC0672b, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            hVar = b.j.c.f66020a;
        }
        if ((i11 & 2) != 0) {
            i10 = b.i.f66006b.a();
        }
        if ((i11 & 4) != 0) {
            z10 = false;
        }
        if ((i11 & 8) != 0) {
            abstractC0672b = b.j.AbstractC0672b.C0673b.f66018a;
        }
        return f(hVar, i10, z10, abstractC0672b);
    }
}