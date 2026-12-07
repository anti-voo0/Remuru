package androidx.activity.result;

import androidx.annotation.g0;
import androidx.annotation.x0;
import b.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: PickVisualMediaRequest.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001:\u0001\u0006B\t\b\u0000¢\u0006\u0004\b\u0002\u0010\u0003R*\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR*\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\r8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R*\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR*\u0010\"\u001a\u00020\u001c2\u0006\u0010\u0005\u001a\u00020\u001c8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u000e\u0010\u001f\"\u0004\b \u0010!R*\u0010%\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u00158\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\u0016\u001a\u0004\b#\u0010\u0018\"\u0004\b$\u0010\u001aR*\u0010+\u001a\u00020&2\u0006\u0010\u0005\u001a\u00020&8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010'\u001a\u0004\b\u0006\u0010(\"\u0004\b)\u0010*R.\u00101\u001a\u0004\u0018\u00010,2\b\u0010\u0005\u001a\u0004\u0018\u00010,8\u0006@@X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010-\u001a\u0004\b\u001d\u0010.\"\u0004\b/\u00100¨\u00062"}, d2 = {"Landroidx/activity/result/o;", "", "<init>", "()V", "Lb/b$j$h;", "value", "a", "Lb/b$j$h;", "e", "()Lb/b$j$h;", "m", "(Lb/b$j$h;)V", "mediaType", "", "b", "I", "c", "()I", "k", "(I)V", "maxItems", "", "Z", "g", "()Z", "n", "(Z)V", "isOrderedSelection", "Lb/b$j$b;", "d", "Lb/b$j$b;", "()Lb/b$j$b;", "j", "(Lb/b$j$b;)V", "defaultTab", "f", "i", "isCustomAccentColorApplied", "", "J", "()J", "h", "(J)V", "accentColor", "Lb/b$j$e;", "Lb/b$j$e;", "()Lb/b$j$e;", "l", "(Lb/b$j$e;)V", "mediaCapabilitiesForTranscoding", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class o {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f1479c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1481e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f1482f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    private b.j.e f1483g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private b.j.h f1477a = b.j.c.f66020a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f1478b = b.i.f66006b.a();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @qd.l
    private b.j.AbstractC0672b f1480d = b.j.AbstractC0672b.C0673b.f66018a;

    /* JADX INFO: compiled from: PickVisualMediaRequest.kt */
    @Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\u00002\b\b\u0001\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00020\u00002\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ\r\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001d\u0010\u001eR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001fR\u0016\u0010\t\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010 R\u0016\u0010\r\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010!R\u0016\u0010\u0011\u001a\u00020\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\n\u0010\"R\u0016\u0010#\u001a\u00020\f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010!R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010$R\u0018\u0010&\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010%¨\u0006'"}, d2 = {"Landroidx/activity/result/o$a;", "", "<init>", "()V", "Lb/b$j$h;", "mediaType", "f", "(Lb/b$j$h;)Landroidx/activity/result/o$a;", "", "maxItems", "d", "(I)Landroidx/activity/result/o$a;", "", "isOrderedSelection", "g", "(Z)Landroidx/activity/result/o$a;", "Lb/b$j$b;", "defaultTab", "c", "(Lb/b$j$b;)Landroidx/activity/result/o$a;", "", "accentColor", "b", "(J)Landroidx/activity/result/o$a;", "Lb/b$j$e;", "mediaCapabilities", "e", "(Lb/b$j$e;)Landroidx/activity/result/o$a;", "Landroidx/activity/result/o;", "a", "()Landroidx/activity/result/o;", "Lb/b$j$h;", "I", "Z", "Lb/b$j$b;", "isCustomAccentColorApplied", "J", "Lb/b$j$e;", "mediaCapabilitiesForTranscoding", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1486c;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private boolean f1488e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private long f1489f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        @qd.m
        private b.j.e f1490g;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.l
        private b.j.h f1484a = b.j.c.f66020a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f1485b = b.i.f66006b.a();

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @qd.l
        private b.j.AbstractC0672b f1487d = b.j.AbstractC0672b.C0673b.f66018a;

        @qd.l
        public final o a() {
            o oVar = new o();
            oVar.m(this.f1484a);
            oVar.k(this.f1485b);
            oVar.n(this.f1486c);
            oVar.j(this.f1487d);
            oVar.i(this.f1488e);
            oVar.h(this.f1489f);
            oVar.l(this.f1490g);
            return oVar;
        }

        @qd.l
        public final a b(long j10) {
            this.f1489f = j10;
            this.f1488e = true;
            return this;
        }

        @qd.l
        public final a c(@qd.l b.j.AbstractC0672b defaultTab) {
            Intrinsics.p(defaultTab, "defaultTab");
            this.f1487d = defaultTab;
            return this;
        }

        @qd.l
        public final a d(@g0(from = 2) int i10) {
            this.f1485b = i10;
            return this;
        }

        @qd.l
        @x0(33)
        public final a e(@qd.m b.j.e eVar) {
            this.f1490g = eVar;
            return this;
        }

        @qd.l
        public final a f(@qd.l b.j.h mediaType) {
            Intrinsics.p(mediaType, "mediaType");
            this.f1484a = mediaType;
            return this;
        }

        @qd.l
        public final a g(boolean z10) {
            this.f1486c = z10;
            return this;
        }
    }

    public final long a() {
        return this.f1482f;
    }

    @qd.l
    public final b.j.AbstractC0672b b() {
        return this.f1480d;
    }

    public final int c() {
        return this.f1478b;
    }

    @qd.m
    public final b.j.e d() {
        return this.f1483g;
    }

    @qd.l
    public final b.j.h e() {
        return this.f1477a;
    }

    public final boolean f() {
        return this.f1481e;
    }

    public final boolean g() {
        return this.f1479c;
    }

    public final void h(long j10) {
        this.f1482f = j10;
    }

    public final void i(boolean z10) {
        this.f1481e = z10;
    }

    public final void j(@qd.l b.j.AbstractC0672b abstractC0672b) {
        Intrinsics.p(abstractC0672b, "<set-?>");
        this.f1480d = abstractC0672b;
    }

    public final void k(int i10) {
        this.f1478b = i10;
    }

    public final void l(@qd.m b.j.e eVar) {
        this.f1483g = eVar;
    }

    public final void m(@qd.l b.j.h hVar) {
        Intrinsics.p(hVar, "<set-?>");
        this.f1477a = hVar;
    }

    public final void n(boolean z10) {
        this.f1479c = z10;
    }
}