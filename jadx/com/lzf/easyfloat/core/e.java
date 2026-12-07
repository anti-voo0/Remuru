package com.lzf.easyfloat.core;

import android.content.Context;
import android.view.View;
import com.lzf.easyfloat.core.d;
import com.lzf.easyfloat.data.FloatConfig;
import com.lzf.easyfloat.utils.h;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: FloatingWindowManager.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0010\u0010\u0011J%\u0010\u0013\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u0012\u001a\u00020\u0006¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001b\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0019\u001a\u00020\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\b\b\u0002\u0010\u001a\u001a\u00020\u0006¢\u0006\u0004\b\u001b\u0010\u001cJ\u0019\u0010\u001d\u001a\u0004\u0018\u00010\u00162\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u001d\u0010\u0018R\u0014\u0010\u001f\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0010\u0010\u001eR#\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00160 8\u0006¢\u0006\f\n\u0004\b\u0013\u0010!\u001a\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/lzf/easyfloat/core/e;", "", "<init>", "()V", "Lcom/lzf/easyfloat/data/FloatConfig;", "config", "", "a", "(Lcom/lzf/easyfloat/data/FloatConfig;)Z", "", "tag", "f", "(Ljava/lang/String;)Ljava/lang/String;", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;Lcom/lzf/easyfloat/data/FloatConfig;)V", "force", "c", "(Ljava/lang/String;Z)Lkotlin/Unit;", "floatTag", "Lcom/lzf/easyfloat/core/d;", "h", "(Ljava/lang/String;)Lcom/lzf/easyfloat/core/d;", "isShow", "needShow", "i", "(ZLjava/lang/String;Z)Lkotlin/Unit;", "e", "Ljava/lang/String;", "DEFAULT_TAG", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/util/concurrent/ConcurrentHashMap;", "g", "()Ljava/util/concurrent/ConcurrentHashMap;", "windowMap", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
public final class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @l
    private static final String f92914b = "default";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    public static final e f92913a = new e();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private static final ConcurrentHashMap<String, d> f92915c = new ConcurrentHashMap<>();

    /* JADX INFO: compiled from: FloatingWindowManager.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"com/lzf/easyfloat/core/e$a", "Lcom/lzf/easyfloat/core/d$a;", "", "success", "", "a", "(Z)V", "easyfloat_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    public static final class a implements d.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ FloatConfig f92916a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ d f92917b;

        a(FloatConfig floatConfig, d dVar) {
            this.f92916a = floatConfig;
            this.f92917b = dVar;
        }

        @Override // com.lzf.easyfloat.core.d.a
        public void a(boolean z10) {
            if (z10) {
                ConcurrentHashMap<String, d> concurrentHashMapG = e.f92913a.g();
                String floatTag = this.f92916a.getFloatTag();
                Intrinsics.m(floatTag);
                concurrentHashMapG.put(floatTag, this.f92917b);
            }
        }
    }

    private e() {
    }

    private final boolean a(FloatConfig floatConfig) {
        String floatTag = floatConfig.getFloatTag();
        if (floatTag == null) {
            floatTag = "default";
        }
        floatConfig.setFloatTag(floatTag);
        ConcurrentHashMap<String, d> concurrentHashMap = f92915c;
        String floatTag2 = floatConfig.getFloatTag();
        Intrinsics.m(floatTag2);
        return concurrentHashMap.containsKey(floatTag2);
    }

    public static /* synthetic */ Unit d(e eVar, String str, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        return eVar.c(str, z10);
    }

    private final String f(String str) {
        return str == null ? "default" : str;
    }

    public static /* synthetic */ Unit j(e eVar, boolean z10, String str, boolean z11, int i10, Object obj) {
        FloatConfig floatConfigR;
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            d dVar = f92915c.get(str);
            z11 = (dVar == null || (floatConfigR = dVar.r()) == null) ? true : floatConfigR.getNeedShow$easyfloat_release();
        }
        return eVar.i(z10, str, z11);
    }

    public final void b(@l Context context, @l FloatConfig config) {
        Function3<Boolean, String, View, Unit> function3E;
        Intrinsics.p(context, "context");
        Intrinsics.p(config, "config");
        if (!a(config)) {
            d dVar = new d(context, config);
            dVar.l(new a(config, dVar));
            return;
        }
        com.lzf.easyfloat.interfaces.d callbacks = config.getCallbacks();
        if (callbacks != null) {
            callbacks.c(false, "Tag exception. You need to set different EasyFloat tag.", null);
        }
        com.lzf.easyfloat.interfaces.a floatCallbacks = config.getFloatCallbacks();
        if (floatCallbacks != null && (function3E = floatCallbacks.a().e()) != null) {
            function3E.r(Boolean.FALSE, "Tag exception. You need to set different EasyFloat tag.", null);
        }
        h.f92979a.i("Tag exception. You need to set different EasyFloat tag.");
    }

    @m
    public final Unit c(@m String str, boolean z10) {
        d dVarE = e(str);
        if (dVarE == null) {
            return null;
        }
        if (z10) {
            dVarE.z(z10);
        } else {
            dVarE.p();
        }
        return Unit.f107790a;
    }

    @m
    public final d e(@m String str) {
        ConcurrentHashMap<String, d> concurrentHashMap = f92915c;
        if (str == null) {
            str = "default";
        }
        return concurrentHashMap.get(str);
    }

    @l
    public final ConcurrentHashMap<String, d> g() {
        return f92915c;
    }

    @m
    public final d h(@m String str) {
        ConcurrentHashMap<String, d> concurrentHashMap = f92915c;
        if (str == null) {
            str = "default";
        }
        return concurrentHashMap.remove(str);
    }

    @m
    public final Unit i(boolean z10, @m String str, boolean z11) {
        d dVarE = e(str);
        if (dVarE == null) {
            return null;
        }
        dVarE.H(z10 ? 0 : 8, z11);
        return Unit.f107790a;
    }
}