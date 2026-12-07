package com.google.android.libraries.places.internal;

import androidx.fragment.app.v0;
import com.google.common.annotations.e;
import com.google.common.base.j0;
import com.google.common.base.s0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Pattern;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbvn extends zzbls {
    private static final Method zzt;
    final zzbwf zzd;
    final zzbwf zze;
    final zzbmu zzf;
    final List zzg;
    final String zzh;

    @h
    String zzi;
    final String zzj;
    final zzbju zzk;
    final zzbjg zzl;
    final long zzm;
    final zzbkj zzn;
    final List zzo;
    private final List zzu;
    private final zzbvk zzv;
    private final zzbvj zzw;
    private static final Logger zzp = Logger.getLogger(zzbvn.class.getName());

    @e
    static final long zza = TimeUnit.MINUTES.toMillis(30);
    static final long zzb = TimeUnit.SECONDS.toMillis(1);
    private static final zzbwf zzq = zzbzq.zzc(zzbsq.zzm);
    private static final zzbju zzr = zzbju.zza();
    private static final zzbjg zzs = zzbjg.zza();

    @e
    static final Pattern zzc = Pattern.compile("[a-zA-Z][a-zA-Z0-9+.-]*:/.*");

    static {
        Method declaredMethod = null;
        try {
            Class cls = Boolean.TYPE;
            declaredMethod = zzbns.class.getDeclaredMethod("getClientInterceptor", cls, cls, cls, cls);
        } catch (ClassNotFoundException e10) {
            zzp.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e10);
        } catch (NoSuchMethodException e11) {
            zzp.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "<clinit>", "Unable to apply census stats", (Throwable) e11);
        }
        zzt = declaredMethod;
    }

    public zzbvn(String str, @h zzbiq zzbiqVar, @h zzbil zzbilVar, zzbvk zzbvkVar, @h zzbvj zzbvjVar) {
        zzbwf zzbwfVar = zzq;
        this.zzd = zzbwfVar;
        this.zze = zzbwfVar;
        this.zzu = new ArrayList();
        this.zzf = zzbmu.zzc();
        this.zzg = new ArrayList();
        this.zzj = "pick_first";
        this.zzk = zzr;
        this.zzl = zzs;
        this.zzm = zza;
        this.zzn = zzbkj.zza();
        this.zzo = new ArrayList();
        j0.F(str, "target");
        this.zzh = str;
        j0.F(zzbvkVar, "clientTransportFactoryBuilder");
        this.zzv = zzbvkVar;
        this.zzw = zzbvjVar;
        zzbkn.zza(this);
    }

    @e
    static zzbvm zze(String str, zzbmu zzbmuVar, Collection collection) {
        URI uri;
        StringBuilder sb2 = new StringBuilder();
        try {
            uri = new URI(str);
        } catch (URISyntaxException e10) {
            sb2.append(e10.getMessage());
            uri = null;
        }
        zzbmr zzbmrVarZzb = uri != null ? zzbmuVar.zzb(uri.getScheme()) : null;
        String strA = "";
        if (zzbmrVarZzb == null && !zzc.matcher(str).matches()) {
            try {
                String strZza = zzbmuVar.zza();
                StringBuilder sb3 = new StringBuilder(String.valueOf(str).length() + 1);
                sb3.append("/");
                sb3.append(str);
                uri = new URI(strZza, "", sb3.toString(), null);
                zzbmrVarZzb = zzbmuVar.zzb(uri.getScheme());
            } catch (URISyntaxException e11) {
                throw new IllegalArgumentException(e11);
            }
        }
        if (zzbmrVarZzb == null) {
            if (sb2.length() > 0) {
                String string = sb2.toString();
                strA = v0.a(new StringBuilder(string.length() + 3), " (", string, ")");
            }
            throw new IllegalArgumentException(String.format("Could not find a NameResolverProvider for %s%s", str, strA));
        }
        if (collection == null || collection.containsAll(zzbmrVarZzb.zze())) {
            return new zzbvm(uri, zzbmrVarZzb);
        }
        throw new IllegalArgumentException(String.format("Address types of NameResolver '%s' for '%s' not supported by transport", uri.getScheme(), str));
    }

    public final zzbvn zza(List list) {
        this.zzu.addAll(list);
        return this;
    }

    public final zzbvn zzb(@h String str) {
        this.zzi = str;
        return this;
    }

    final int zzc() {
        this.zzw.zza();
        return 443;
    }

    @Override // com.google.android.libraries.places.internal.zzbls
    public final zzblq zzd() {
        zzbiu zzbiuVar;
        zzbph zzbphVarZza = this.zzv.zza();
        int i10 = zzcas.zzc;
        zzbvm zzbvmVarZze = zze(this.zzh, this.zzf, Collections.singleton(InetSocketAddress.class));
        URI uri = zzbvmVarZze.zza;
        zzbmr zzbmrVar = zzbvmVarZze.zzb;
        zzbrx zzbrxVar = new zzbrx();
        zzbzq zzbzqVarZzc = zzbzq.zzc(zzbsq.zzm);
        s0 s0Var = zzbsq.zzo;
        uri.toString();
        List list = this.zzu;
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it = list.iterator();
        while (true) {
            zzbiu zzbiuVar2 = null;
            if (!it.hasNext()) {
                zzbkn.zzb();
                Method method = zzt;
                if (method != null) {
                    try {
                        Boolean bool = Boolean.TRUE;
                        zzbiuVar = (zzbiu) method.invoke(null, bool, bool, Boolean.FALSE, bool);
                    } catch (IllegalAccessException e10) {
                        zzp.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e10);
                        zzbiuVar = null;
                    } catch (InvocationTargetException e11) {
                        zzp.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e11);
                        zzbiuVar = null;
                    }
                } else {
                    zzbiuVar = null;
                }
                if (zzbiuVar != null) {
                    arrayList.add(0, zzbiuVar);
                }
                try {
                    zzbiuVar2 = (zzbiu) zzbnt.class.getDeclaredMethod("getClientInterceptor", null).invoke(null, null);
                } catch (ClassNotFoundException e12) {
                    zzp.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e12);
                } catch (IllegalAccessException e13) {
                    zzp.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e13);
                } catch (NoSuchMethodException e14) {
                    zzp.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e14);
                } catch (InvocationTargetException e15) {
                    zzp.logp(Level.FINE, "io.grpc.internal.ManagedChannelImplBuilder", "getEffectiveInterceptors", "Unable to apply census stats", (Throwable) e15);
                }
                if (zzbiuVar2 != null) {
                    arrayList.add(0, zzbiuVar2);
                }
                return new zzbvp(new zzbvi(this, zzbphVarZza, uri, zzbmrVar, zzbrxVar, zzbzqVarZzc, s0Var, arrayList, zzbzv.zza));
            }
            zzbiu zzbiuVar3 = (zzbiu) it.next();
            if (zzbiuVar3 instanceof zzbvl) {
                zzblr zzblrVar = ((zzbvl) zzbiuVar3).zza;
                throw null;
            }
            arrayList.add(zzbiuVar3);
        }
    }
}