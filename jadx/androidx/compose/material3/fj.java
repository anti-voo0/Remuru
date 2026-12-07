package androidx.compose.material3;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: ListItem.kt */
/* JADX INFO: loaded from: classes.dex */
@androidx.compose.runtime.z2
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0007\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\n\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJg\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\b\b\u0002\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0016\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0016\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0017\u0010\u0011J\u000f\u0010\u0018\u001a\u00020\u0002H\u0001¢\u0006\u0004\b\u0018\u0010\u0011J\u0017\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0019\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u001a\u001a\u0004\b\u001c\u0010\u0011R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001a\u001a\u0004\b\u001f\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u001a\u001a\u0004\b!\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001a\u001a\u0004\b#\u0010\u0011R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001a\u001a\u0004\b \u0010\u0011R\u0017\u0010\n\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\"\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b$\u0010\u0011¨\u0006%"}, d2 = {"Landroidx/compose/material3/fj;", "", "Landroidx/compose/ui/graphics/h2;", "containerColor", "headlineColor", "leadingIconColor", "overlineColor", "supportingTextColor", "trailingIconColor", "disabledHeadlineColor", "disabledLeadingIconColor", "disabledTrailingIconColor", "<init>", "(JJJJJJJJJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "b", "(JJJJJJJJJ)Landroidx/compose/material3/fj;", "a", "()J", "", "enabled", "m", "(Z)J", "n", "o", "p", "q", "J", "d", "h", "c", "i", "j", "e", "k", "f", "l", "g", "material3"}, k = 1, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nListItem.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemColors\n+ 2 Color.kt\nandroidx/compose/ui/graphics/ColorKt\n*L\n1#1,769:1\n646#2:770\n635#2:771\n646#2:772\n635#2:773\n646#2:774\n635#2:775\n646#2:776\n635#2:777\n646#2:778\n635#2:779\n646#2:780\n635#2:781\n646#2:782\n635#2:783\n646#2:784\n635#2:785\n646#2:786\n635#2:787\n*S KotlinDebug\n*F\n+ 1 ListItem.kt\nandroidx/compose/material3/ListItemColors\n*L\n657#1:770\n657#1:771\n658#1:772\n658#1:773\n659#1:774\n659#1:775\n660#1:776\n660#1:777\n661#1:778\n661#1:779\n662#1:780\n662#1:781\n663#1:782\n663#1:783\n665#1:784\n665#1:785\n667#1:786\n667#1:787\n*E\n"})
public final class fj {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final int f22004j = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final long f22005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final long f22006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final long f22007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final long f22008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final long f22009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final long f22010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final long f22011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final long f22012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final long f22013i;

    public /* synthetic */ fj(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, DefaultConstructorMarker defaultConstructorMarker) {
        this(j10, j11, j12, j13, j14, j15, j16, j17, j18);
    }

    public static /* synthetic */ fj c(fj fjVar, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, int i10, Object obj) {
        long j19;
        long j20;
        long j21 = (i10 & 1) != 0 ? fjVar.f22005a : j10;
        long j22 = (i10 & 2) != 0 ? fjVar.f22006b : j11;
        long j23 = (i10 & 4) != 0 ? fjVar.f22007c : j12;
        long j24 = (i10 & 8) != 0 ? fjVar.f22008d : j13;
        long j25 = (i10 & 16) != 0 ? fjVar.f22009e : j14;
        long j26 = (i10 & 32) != 0 ? fjVar.f22010f : j15;
        long j27 = (i10 & 64) != 0 ? fjVar.f22011g : j16;
        long j28 = j21;
        long j29 = (i10 & 128) != 0 ? fjVar.f22012h : j17;
        if ((i10 & 256) != 0) {
            j20 = j29;
            j19 = fjVar.f22013i;
        } else {
            j19 = j18;
            j20 = j29;
        }
        return fjVar.b(j28, j22, j23, j24, j25, j26, j27, j20, j19);
    }

    public final long a() {
        return this.f22005a;
    }

    @qd.l
    public final fj b(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18) {
        return new fj(j10 != 16 ? j10 : this.f22005a, j11 != 16 ? j11 : this.f22006b, j12 != 16 ? j12 : this.f22007c, j13 != 16 ? j13 : this.f22008d, j14 != 16 ? j14 : this.f22009e, j15 != 16 ? j15 : this.f22010f, j16 != 16 ? j16 : this.f22011g, j17 != 16 ? j17 : this.f22012h, j18 != 16 ? j18 : this.f22013i);
    }

    public final long d() {
        return this.f22005a;
    }

    public final long e() {
        return this.f22011g;
    }

    public final long f() {
        return this.f22012h;
    }

    public final long g() {
        return this.f22013i;
    }

    public final long h() {
        return this.f22006b;
    }

    public final long i() {
        return this.f22007c;
    }

    public final long j() {
        return this.f22008d;
    }

    public final long k() {
        return this.f22009e;
    }

    public final long l() {
        return this.f22010f;
    }

    @androidx.compose.runtime.a9
    public final long m(boolean z10) {
        return z10 ? this.f22006b : this.f22011g;
    }

    @androidx.compose.runtime.a9
    public final long n(boolean z10) {
        return z10 ? this.f22007c : this.f22012h;
    }

    @androidx.compose.runtime.a9
    public final long o() {
        return this.f22008d;
    }

    @androidx.compose.runtime.a9
    public final long p() {
        return this.f22009e;
    }

    @androidx.compose.runtime.a9
    public final long q(boolean z10) {
        return z10 ? this.f22010f : this.f22013i;
    }

    private fj(long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18) {
        this.f22005a = j10;
        this.f22006b = j11;
        this.f22007c = j12;
        this.f22008d = j13;
        this.f22009e = j14;
        this.f22010f = j15;
        this.f22011g = j16;
        this.f22012h = j17;
        this.f22013i = j18;
    }
}