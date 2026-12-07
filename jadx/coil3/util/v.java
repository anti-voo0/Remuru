package coil3.util;

import coil3.size.a;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: hardwareBitmaps.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0002\u0018\u0000 \u000b2\u00020\u0001:\u0001\tB\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\r¨\u0006\u000e"}, d2 = {"Lcoil3/util/v;", "Lcoil3/util/q;", "Lcoil3/util/w;", "logger", "<init>", "(Lcoil3/util/w;)V", "Lcoil3/size/i;", "size", "", "a", "(Lcoil3/size/i;)Z", "b", "()Z", "Lcoil3/util/w;", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nhardwareBitmaps.kt\nKotlin\n*S Kotlin\n*F\n+ 1 hardwareBitmaps.kt\ncoil3/util/LimitedFileDescriptorHardwareBitmapService\n+ 2 Dimension.kt\ncoil3/size/DimensionKt\n*L\n1#1,218:1\n43#2:219\n43#2:220\n*S KotlinDebug\n*F\n+ 1 hardwareBitmaps.kt\ncoil3/util/LimitedFileDescriptorHardwareBitmapService\n*L\n46#1:219\n47#1:220\n*E\n"})
final class v implements q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @qd.l
    public static final a f69665b = new a();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int f69666c = 100;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.m
    private final w f69667a;

    /* JADX INFO: compiled from: hardwareBitmaps.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcoil3/util/v$a;", "", "<init>", "()V", "", "MIN_SIZE_DIMENSION", "I", "coil-core_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a {
        private a() {
        }

        public a(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    public v(@qd.m w wVar) {
        this.f69667a = wVar;
    }

    @Override // coil3.util.q
    public boolean a(@qd.l coil3.size.i iVar) {
        coil3.size.a aVarF = iVar.f();
        if ((aVarF instanceof a.C0700a ? ((a.C0700a) aVarF).h() : Integer.MAX_VALUE) <= 100) {
            return false;
        }
        coil3.size.a aVarE = iVar.e();
        return (aVarE instanceof a.C0700a ? ((a.C0700a) aVarE).h() : Integer.MAX_VALUE) > 100;
    }

    @Override // coil3.util.q
    public boolean b() {
        return m.f69648a.b(this.f69667a);
    }
}