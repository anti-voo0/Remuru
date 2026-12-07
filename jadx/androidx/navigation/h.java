package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.net.Uri;
import androidx.navigation.g;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;

/* JADX INFO: compiled from: ActivityNavigatorDestinationBuilder.android.kt */
/* JADX INFO: loaded from: classes3.dex */
@d2
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001b\b\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0019\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u0007\u0010\u000bB>\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0006\b\u0001\u0012\u00020\r0\f\u0012\u001b\u0010\u0012\u001a\u0017\u0012\u0004\u0012\u00020\u000f\u0012\r\u0012\u000b\u0012\u0002\b\u00030\u0010¢\u0006\u0002\b\u00110\u000e¢\u0006\u0004\b\u0007\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R$\u0010 \u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR,\u0010(\u001a\f\u0012\u0006\b\u0001\u0012\u00020!\u0018\u00010\f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010,\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010\u001b\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR$\u00104\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u00108\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b5\u0010\u001b\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001f¨\u00069"}, d2 = {"Landroidx/navigation/h;", "Landroidx/navigation/c2;", "Landroidx/navigation/g$b;", "Landroidx/navigation/g;", "navigator", "", "id", "<init>", "(Landroidx/navigation/g;I)V", "", "route", "(Landroidx/navigation/g;Ljava/lang/String;)V", "Lkotlin/reflect/KClass;", "", "", "Lkotlin/reflect/KType;", "Landroidx/navigation/g3;", "Lkotlin/jvm/JvmSuppressWildcards;", "typeMap", "(Landroidx/navigation/g;Lkotlin/reflect/KClass;Ljava/util/Map;)V", "q", "()Landroidx/navigation/g$b;", "Landroid/content/Context;", "i", "Landroid/content/Context;", "context", "j", "Ljava/lang/String;", "v", "()Ljava/lang/String;", "A", "(Ljava/lang/String;)V", "targetPackage", "Landroid/app/Activity;", "k", "Lkotlin/reflect/KClass;", "s", "()Lkotlin/reflect/KClass;", "x", "(Lkotlin/reflect/KClass;)V", "activityClass", "l", "r", "w", "action", "Landroid/net/Uri;", "m", "Landroid/net/Uri;", "t", "()Landroid/net/Uri;", "y", "(Landroid/net/Uri;)V", "data", "n", "u", "z", "dataPattern", "navigation-runtime_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
public final class h extends c2<g.b> {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @qd.l
    private Context f59093i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @qd.m
    private String f59094j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    @qd.m
    private KClass<? extends Activity> f59095k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    @qd.m
    private String f59096l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @qd.m
    private Uri f59097m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @qd.m
    private String f59098n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @Deprecated(message = "Use routes to create your ActivityNavigatorDestinationBuilder instead", replaceWith = @ReplaceWith(expression = "ActivityNavigatorDestinationBuilder(navigator, route = id.toString())", imports = {}))
    public h(@qd.l g navigator, @androidx.annotation.d0 int i10) {
        super(navigator, i10);
        Intrinsics.p(navigator, "navigator");
        this.f59093i = navigator.t();
    }

    public final void A(@qd.m String str) {
        this.f59094j = str;
    }

    @Override // androidx.navigation.c2
    @qd.l
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public g.b d() {
        g.b bVar = (g.b) super.d();
        bVar.I0(this.f59094j);
        KClass<? extends Activity> kClass = this.f59095k;
        if (kClass != null) {
            bVar.D0(new ComponentName(this.f59093i, (Class<?>) JvmClassMappingKt.e(kClass)));
        }
        bVar.C0(this.f59096l);
        bVar.E0(this.f59097m);
        bVar.F0(this.f59098n);
        return bVar;
    }

    @qd.m
    public final String r() {
        return this.f59096l;
    }

    @qd.m
    public final KClass<? extends Activity> s() {
        return this.f59095k;
    }

    @qd.m
    public final Uri t() {
        return this.f59097m;
    }

    @qd.m
    public final String u() {
        return this.f59098n;
    }

    @qd.m
    public final String v() {
        return this.f59094j;
    }

    public final void w(@qd.m String str) {
        this.f59096l = str;
    }

    public final void x(@qd.m KClass<? extends Activity> kClass) {
        this.f59095k = kClass;
    }

    public final void y(@qd.m Uri uri) {
        this.f59097m = uri;
    }

    public final void z(@qd.m String str) {
        this.f59098n = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@qd.l g navigator, @qd.l String route) {
        super(navigator, route);
        Intrinsics.p(navigator, "navigator");
        Intrinsics.p(route, "route");
        this.f59093i = navigator.t();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(@qd.l g navigator, @qd.l KClass<? extends Object> route, @qd.l Map<KType, g3<?>> typeMap) {
        super(navigator, route, typeMap);
        Intrinsics.p(navigator, "navigator");
        Intrinsics.p(route, "route");
        Intrinsics.p(typeMap, "typeMap");
        this.f59093i = navigator.t();
    }
}