package okio;

import java.util.Arrays;
import kotlin.Metadata;
import kotlin.collections.ArraysKt;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: Segment.kt */
/* JADX INFO: loaded from: classes7.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\f\b\u0000\u0018\u0000 \"2\u00020\u0001:\u0001\u0018B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B1\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t¢\u0006\u0004\b\u0002\u0010\fJ\r\u0010\r\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\u0000¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0010\u0010\u000eJ\u0015\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0000¢\u0006\u0004\b\u0012\u0010\u0013J\u0015\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0018\u0010\u0003J\u001d\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0019\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001cR\u0016\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u001dR\u0016\u0010\n\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001eR\u0016\u0010\u000b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u001eR\u0018\u0010 \u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u000f\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u00008\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001f¨\u0006#"}, d2 = {"Lokio/x0;", "", "<init>", "()V", "", "data", "", "pos", "limit", "", "shared", "owner", "([BIIZZ)V", "d", "()Lokio/x0;", "f", "b", "segment", "c", "(Lokio/x0;)Lokio/x0;", "byteCount", "e", "(I)Lokio/x0;", "", "a", "sink", "g", "(Lokio/x0;I)V", "[B", "I", "Z", "Lokio/x0;", "next", "prev", "h", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSegment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Segment.kt\nokio/Segment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,187:1\n1#2:188\n*E\n"})
public final class x0 {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    @qd.l
    public static final a f115984h = new a();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final int f115985i = 8192;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f115986j = 1024;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    @JvmField
    public final byte[] f115987a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @JvmField
    public int f115988b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @JvmField
    public int f115989c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @JvmField
    public boolean f115990d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @JvmField
    public boolean f115991e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.m
    @JvmField
    public x0 f115992f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.m
    @JvmField
    public x0 f115993g;

    /* JADX INFO: compiled from: Segment.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0006¨\u0006\b"}, d2 = {"Lokio/x0$a;", "", "<init>", "()V", "", "SHARE_MINIMUM", "I", "SIZE", "okio"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public x0() {
        this.f115987a = new byte[8192];
        this.f115991e = true;
        this.f115990d = false;
    }

    public final void a() {
        int i10;
        x0 x0Var = this.f115993g;
        if (x0Var == this) {
            throw new IllegalStateException("cannot compact");
        }
        Intrinsics.m(x0Var);
        if (x0Var.f115991e) {
            int i11 = this.f115989c - this.f115988b;
            x0 x0Var2 = this.f115993g;
            Intrinsics.m(x0Var2);
            int i12 = 8192 - x0Var2.f115989c;
            x0 x0Var3 = this.f115993g;
            Intrinsics.m(x0Var3);
            if (x0Var3.f115990d) {
                i10 = 0;
            } else {
                x0 x0Var4 = this.f115993g;
                Intrinsics.m(x0Var4);
                i10 = x0Var4.f115988b;
            }
            if (i11 > i12 + i10) {
                return;
            }
            x0 x0Var5 = this.f115993g;
            Intrinsics.m(x0Var5);
            g(x0Var5, i11);
            b();
            y0.d(this);
        }
    }

    @qd.m
    public final x0 b() {
        x0 x0Var = this.f115992f;
        if (x0Var == this) {
            x0Var = null;
        }
        x0 x0Var2 = this.f115993g;
        Intrinsics.m(x0Var2);
        x0Var2.f115992f = this.f115992f;
        x0 x0Var3 = this.f115992f;
        Intrinsics.m(x0Var3);
        x0Var3.f115993g = this.f115993g;
        this.f115992f = null;
        this.f115993g = null;
        return x0Var;
    }

    @qd.l
    public final x0 c(@qd.l x0 segment) {
        Intrinsics.p(segment, "segment");
        segment.f115993g = this;
        segment.f115992f = this.f115992f;
        x0 x0Var = this.f115992f;
        Intrinsics.m(x0Var);
        x0Var.f115993g = segment;
        this.f115992f = segment;
        return segment;
    }

    @qd.l
    public final x0 d() {
        this.f115990d = true;
        return new x0(this.f115987a, this.f115988b, this.f115989c, true, false);
    }

    @qd.l
    public final x0 e(int i10) {
        x0 x0VarE;
        if (i10 <= 0 || i10 > this.f115989c - this.f115988b) {
            throw new IllegalArgumentException("byteCount out of range");
        }
        if (i10 >= 1024) {
            x0VarE = d();
        } else {
            x0VarE = y0.e();
            byte[] bArr = this.f115987a;
            byte[] bArr2 = x0VarE.f115987a;
            int i11 = this.f115988b;
            ArraysKt.E0(bArr, bArr2, 0, i11, i11 + i10, 2, null);
        }
        x0VarE.f115989c = x0VarE.f115988b + i10;
        this.f115988b += i10;
        x0 x0Var = this.f115993g;
        Intrinsics.m(x0Var);
        x0Var.c(x0VarE);
        return x0VarE;
    }

    @qd.l
    public final x0 f() {
        byte[] bArr = this.f115987a;
        byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
        Intrinsics.o(bArrCopyOf, "copyOf(...)");
        return new x0(bArrCopyOf, this.f115988b, this.f115989c, false, true);
    }

    public final void g(@qd.l x0 sink, int i10) {
        Intrinsics.p(sink, "sink");
        if (!sink.f115991e) {
            throw new IllegalStateException("only owner can write");
        }
        int i11 = sink.f115989c;
        if (i11 + i10 > 8192) {
            if (sink.f115990d) {
                throw new IllegalArgumentException();
            }
            int i12 = sink.f115988b;
            if ((i11 + i10) - i12 > 8192) {
                throw new IllegalArgumentException();
            }
            byte[] bArr = sink.f115987a;
            ArraysKt.E0(bArr, bArr, 0, i12, i11, 2, null);
            sink.f115989c -= sink.f115988b;
            sink.f115988b = 0;
        }
        byte[] bArr2 = this.f115987a;
        byte[] bArr3 = sink.f115987a;
        int i13 = sink.f115989c;
        int i14 = this.f115988b;
        ArraysKt.v0(bArr2, bArr3, i13, i14, i14 + i10);
        sink.f115989c += i10;
        this.f115988b += i10;
    }

    public x0(@qd.l byte[] data, int i10, int i11, boolean z10, boolean z11) {
        Intrinsics.p(data, "data");
        this.f115987a = data;
        this.f115988b = i10;
        this.f115989c = i11;
        this.f115990d = z10;
        this.f115991e = z11;
    }
}