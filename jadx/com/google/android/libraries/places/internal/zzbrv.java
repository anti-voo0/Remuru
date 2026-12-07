package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.VerifyException;
import com.google.common.base.j0;
import com.google.common.base.q0;
import com.google.common.base.v0;
import com.google.common.base.y0;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.logging.Level;
import java.util.logging.Logger;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbrv extends zzbmq {

    @e
    static final boolean zza;

    @e
    static final boolean zzb;

    @e
    protected static final boolean zzc;
    private static final Logger zzg;
    private static final Set zzh;
    private static final String zzi;
    private static final String zzj;
    private static final String zzk;
    private static final zzbru zzl;
    private static String zzm;
    private zzbmm zzA;

    @e
    final zzbmy zzd;
    protected boolean zzf;
    private final String zzp;
    private final String zzq;
    private final int zzr;
    private final zzbwf zzs;
    private final long zzt;
    private final zzbno zzu;
    private final zzbmp zzv;
    private final q0 zzw;
    private boolean zzx;
    private Executor zzy;
    private boolean zzz;
    private final Random zzn = new Random();
    protected volatile zzbrl zze = zzbrn.INSTANCE;
    private final AtomicReference zzo = new AtomicReference();

    static {
        Logger logger = Logger.getLogger(zzbrv.class.getName());
        zzg = logger;
        zzh = Collections.unmodifiableSet(new HashSet(Arrays.asList("clientLanguage", "percentage", "clientHostname", "serviceConfig")));
        String property = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi", "true");
        zzi = property;
        String property2 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_jndi_localhost", "false");
        zzj = property2;
        String property3 = System.getProperty("io.grpc.internal.DnsNameResolverProvider.enable_service_config", "false");
        zzk = property3;
        zza = Boolean.parseBoolean(property);
        zzb = Boolean.parseBoolean(property2);
        zzc = Boolean.parseBoolean(property3);
        zzbru zzbruVar = null;
        try {
            try {
                try {
                    zzbru zzbruVar2 = (zzbru) Class.forName("io.grpc.internal.JndiResourceResolverFactory", true, zzbrv.class.getClassLoader()).asSubclass(zzbru.class).getConstructor(null).newInstance(null);
                    if (zzbruVar2.zzb() != null) {
                        logger.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "JndiResourceResolverFactory not available, skipping.", zzbruVar2.zzb());
                    } else {
                        zzbruVar = zzbruVar2;
                    }
                } catch (Exception e10) {
                    zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't construct JndiResourceResolverFactory, skipping.", (Throwable) e10);
                }
            } catch (Exception e11) {
                zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Can't find JndiResourceResolverFactory ctor, skipping.", (Throwable) e11);
            }
        } catch (ClassCastException e12) {
            zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to cast JndiResourceResolverFactory, skipping.", (Throwable) e12);
        } catch (ClassNotFoundException e13) {
            zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "getResourceResolverFactory", "Unable to find JndiResourceResolverFactory, skipping.", (Throwable) e13);
        }
        zzl = zzbruVar;
    }

    protected zzbrv(@h String str, String str2, zzbmj zzbmjVar, zzbzo zzbzoVar, q0 q0Var, boolean z10) {
        j0.F(zzbmjVar, "args");
        j0.F(str2, "name");
        URI uriCreate = URI.create("//".concat(str2));
        j0.u(uriCreate.getHost() != null, "Invalid DNS name: %s", str2);
        String authority = uriCreate.getAuthority();
        j0.V(authority, "nameUri (%s) doesn't have an authority", uriCreate);
        this.zzp = authority;
        this.zzq = uriCreate.getHost();
        if (uriCreate.getPort() == -1) {
            this.zzr = zzbmjVar.zza();
        } else {
            this.zzr = uriCreate.getPort();
        }
        zzbmy zzbmyVarZzb = zzbmjVar.zzb();
        j0.F(zzbmyVarZzb, "proxyDetector");
        this.zzd = zzbmyVarZzb;
        Executor executorZzf = zzbmjVar.zzf();
        if (executorZzf != null) {
            this.zzs = new zzbsb(executorZzf);
        } else {
            this.zzs = zzbzq.zzc(zzbzoVar);
        }
        long nanos = 0;
        if (!z10) {
            String property = System.getProperty("networkaddress.cache.ttl");
            long j10 = 30;
            if (property != null) {
                try {
                    j10 = Long.parseLong(property);
                } catch (NumberFormatException unused) {
                    zzg.logp(Level.WARNING, "io.grpc.internal.DnsNameResolver", "getNetworkAddressCacheTtlNanos", "Property({0}) valid is not valid number format({1}), fall back to default({2})", new Object[]{"networkaddress.cache.ttl", property, 30L});
                }
            }
            nanos = j10 > 0 ? TimeUnit.SECONDS.toNanos(j10) : j10;
        }
        this.zzt = nanos;
        j0.F(q0Var, "stopwatch");
        this.zzw = q0Var;
        zzbno zzbnoVarZzc = zzbmjVar.zzc();
        j0.F(zzbnoVarZzc, "syncContext");
        this.zzu = zzbnoVarZzc;
        zzbmp zzbmpVarZze = zzbmjVar.zze();
        j0.F(zzbmpVarZze, "serviceConfigParser");
        this.zzv = zzbmpVarZze;
    }

    private final void zzm() {
        if (this.zzz || this.zzx) {
            return;
        }
        if (this.zzf) {
            long j10 = this.zzt;
            if (j10 != 0 && (j10 <= 0 || this.zzw.g(TimeUnit.NANOSECONDS) <= j10)) {
                return;
            }
        }
        this.zzz = true;
        this.zzy.execute(new zzbrs(this, this.zzA));
    }

    private static String zzn() {
        if (zzm == null) {
            try {
                zzm = InetAddress.getLocalHost().getHostName();
            } catch (UnknownHostException e10) {
                throw new RuntimeException(e10);
            }
        }
        return zzm;
    }

    @Override // com.google.android.libraries.places.internal.zzbmq
    public final String zza() {
        return this.zzp;
    }

    @Override // com.google.android.libraries.places.internal.zzbmq
    public final void zzb(zzbmm zzbmmVar) {
        j0.h0(this.zzA == null, "already started");
        this.zzy = (Executor) this.zzs.zza();
        j0.F(zzbmmVar, "listener");
        this.zzA = zzbmmVar;
        zzm();
    }

    @Override // com.google.android.libraries.places.internal.zzbmq
    public final void zzc() {
        if (this.zzx) {
            return;
        }
        this.zzx = true;
        Executor executor = this.zzy;
        if (executor != null) {
            this.zzs.zzb(executor);
            this.zzy = null;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbmq
    public final void zzd() {
        j0.h0(this.zzA != null, "not started");
        zzm();
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01d9 A[LOOP:2: B:67:0x012f->B:110:0x01d9, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0262 A[Catch: Exception -> 0x0047, TRY_ENTER, TryCatch #4 {Exception -> 0x0047, blocks: (B:4:0x0018, B:5:0x0025, B:7:0x002b, B:10:0x004a, B:137:0x0262, B:138:0x026f), top: B:143:0x000a }] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x01d8 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0191 A[Catch: RuntimeException -> 0x015d, TryCatch #3 {RuntimeException -> 0x015d, blocks: (B:69:0x0139, B:70:0x0141, B:72:0x0147, B:75:0x0160, B:77:0x0168, B:79:0x016e, B:80:0x0172, B:82:0x0178, B:86:0x0189, B:88:0x0191, B:93:0x019e, B:96:0x01ab, B:98:0x01b3, B:100:0x01b9, B:101:0x01bd, B:103:0x01c3, B:105:0x01cf, B:111:0x01dc, B:112:0x01eb), top: B:141:0x0139 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ab A[Catch: RuntimeException -> 0x015d, TryCatch #3 {RuntimeException -> 0x015d, blocks: (B:69:0x0139, B:70:0x0141, B:72:0x0147, B:75:0x0160, B:77:0x0168, B:79:0x016e, B:80:0x0172, B:82:0x0178, B:86:0x0189, B:88:0x0191, B:93:0x019e, B:96:0x01ab, B:98:0x01b3, B:100:0x01b9, B:101:0x01bd, B:103:0x01c3, B:105:0x01cf, B:111:0x01dc, B:112:0x01eb), top: B:141:0x0139 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    protected final zzbrm zze(boolean z10) throws Throwable {
        Exception exc;
        zzbrt zzbrtVarZza;
        zzbru zzbruVar;
        zzbmk zzbmkVarZzb;
        ArrayList arrayList;
        List listZzc;
        Double dZze;
        Map mapZzd = null;
        zzbrm zzbrmVar = new zzbrm(null);
        try {
            try {
                List listUnmodifiableList = Collections.unmodifiableList(Arrays.asList(InetAddress.getAllByName(this.zzq)));
                ArrayList arrayList2 = new ArrayList(listUnmodifiableList.size());
                Iterator it = listUnmodifiableList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(new zzbjw(Collections.singletonList(new InetSocketAddress((InetAddress) it.next(), this.zzr)), zzbik.zza));
                }
                zzbrmVar.zzd(Collections.unmodifiableList(arrayList2));
                if (zzc) {
                    String str = this.zzq;
                    List<String> listZza = Collections.EMPTY_LIST;
                    boolean z11 = zza;
                    boolean z12 = zzb;
                    if (z11) {
                        if (!"localhost".equalsIgnoreCase(str)) {
                            if (!str.contains(":")) {
                                boolean z13 = true;
                                for (int i10 = 0; i10 < str.length(); i10++) {
                                    char cCharAt = str.charAt(i10);
                                    if (cCharAt != '.') {
                                        z13 &= cCharAt >= '0' && cCharAt <= '9';
                                    }
                                }
                                if (z13) {
                                }
                            }
                            zzbrtVarZza = null;
                        } else if (z12) {
                            zzbrtVarZza = (zzbrt) this.zzo.get();
                            if (zzbrtVarZza == null && (zzbruVar = zzl) != null) {
                                zzbrtVarZza = zzbruVar.zza();
                            }
                        } else {
                            zzbrtVarZza = null;
                        }
                        if (zzbrtVarZza != null) {
                            try {
                                listZza = zzbrtVarZza.zza();
                            } catch (Exception e10) {
                                zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveServiceConfig", "ServiceConfig resolution failure", (Throwable) e10);
                            }
                        }
                        if (listZza.isEmpty()) {
                            zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveServiceConfig", "No TXT records found for {0}", new Object[]{this.zzq});
                        } else {
                            Random random = this.zzn;
                            String strZzn = zzn();
                            try {
                                arrayList = new ArrayList();
                            } catch (IOException e11) {
                                e = e11;
                                zzbmkVarZzb = zzbmk.zzb(zzbng.zzc.zze("failed to parse TXT records").zzd(e));
                            } catch (RuntimeException e12) {
                                e = e12;
                                zzbmkVarZzb = zzbmk.zzb(zzbng.zzc.zze("failed to parse TXT records").zzd(e));
                            }
                            for (String str2 : listZza) {
                                if (str2.startsWith("grpc_config=")) {
                                    Object objZza = zzbtt.zza(str2.substring(12));
                                    if (!(objZza instanceof List)) {
                                        throw new ClassCastException("wrong type ".concat(String.valueOf(objZza)));
                                    }
                                    List list = (List) objZza;
                                    zzbtu.zzj(list);
                                    arrayList.addAll(list);
                                    zzbmk zzbmkVarZzb2 = zzbmkVarZzb != null ? zzbmkVarZzb.zzd() != null ? zzbmk.zzb(zzbmkVarZzb.zzd()) : this.zzv.zza((Map) zzbmkVarZzb.zzc()) : null;
                                    zzbrmVar.zzf(zzbmkVarZzb2);
                                } else {
                                    zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "parseTxtResults", "Ignoring non service config {0}", new Object[]{str2});
                                }
                            }
                            int size = arrayList.size();
                            Map map = null;
                            int i11 = 0;
                            while (i11 < size) {
                                Object obj = arrayList.get(i11);
                                i11++;
                                Map map2 = (Map) obj;
                                try {
                                    for (Map.Entry entry : map2.entrySet()) {
                                        y0.q(zzh.contains(entry.getKey()), "Bad key: %s", entry);
                                    }
                                    listZzc = zzbtu.zzc(map2, "clientLanguage");
                                } catch (RuntimeException e13) {
                                    zzbmkVarZzb = zzbmk.zzb(zzbng.zzc.zze("failed to pick service config choice").zzd(e13));
                                }
                                if (listZzc == null || listZzc.isEmpty()) {
                                    dZze = zzbtu.zze(map2, "percentage");
                                    if (dZze == null) {
                                        List listZzc2 = zzbtu.zzc(map2, "clientHostname");
                                        if (listZzc2 != null && !listZzc2.isEmpty()) {
                                            Iterator it2 = listZzc2.iterator();
                                            while (it2.hasNext()) {
                                                if (((String) it2.next()).equals(strZzn)) {
                                                }
                                            }
                                            map = null;
                                            if (map == null) {
                                                break;
                                            }
                                            mapZzd = null;
                                        }
                                        mapZzd = zzbtu.zzd(map2, "serviceConfig");
                                        if (mapZzd == null) {
                                            throw new VerifyException(String.format("key '%s' missing in '%s'", map2, "serviceConfig"));
                                        }
                                        map = mapZzd;
                                        if (map == null) {
                                        }
                                        if (zzbmkVarZzb != null) {
                                        }
                                        zzbrmVar.zzf(zzbmkVarZzb2);
                                    } else {
                                        int iIntValue = dZze.intValue();
                                        y0.q(iIntValue >= 0 && iIntValue <= 100, "Bad percentage: %s", dZze);
                                        if (random.nextInt(100) < iIntValue) {
                                        }
                                        map = null;
                                        if (map == null) {
                                        }
                                    }
                                } else {
                                    Iterator it3 = listZzc.iterator();
                                    while (it3.hasNext()) {
                                        if ("java".equalsIgnoreCase((String) it3.next())) {
                                            dZze = zzbtu.zze(map2, "percentage");
                                            if (dZze == null) {
                                            }
                                        }
                                    }
                                    map = mapZzd;
                                    if (map == null) {
                                    }
                                }
                            }
                            zzbmkVarZzb = map == null ? null : zzbmk.zza(map);
                            if (zzbmkVarZzb != null) {
                            }
                            zzbrmVar.zzf(zzbmkVarZzb2);
                        }
                        zzbrmVar.zzf(zzbmkVarZzb2);
                    }
                }
                return zzbrmVar;
            } catch (Exception e14) {
                zzbrmVar.zzb(zzbng.zzi.zze("Unable to resolve host ".concat(String.valueOf(this.zzq))).zzd(e14));
                return zzbrmVar;
            }
        } catch (Exception e15) {
            try {
                v0.w(e15);
                throw new RuntimeException(e15);
            } catch (Throwable th) {
                th = th;
                exc = e15;
                if (exc != null) {
                    zzg.logp(Level.FINE, "io.grpc.internal.DnsNameResolver", "resolveAddresses", "Address resolution failure", (Throwable) exc);
                }
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            exc = null;
            if (exc != null) {
            }
            throw th;
        }
    }

    final /* synthetic */ zzbjw zzf() throws IOException {
        zzbmx zzbmxVarZza = this.zzd.zza(InetSocketAddress.createUnresolved(this.zzq, this.zzr));
        if (zzbmxVarZza == null) {
            return null;
        }
        return new zzbjw(Collections.singletonList(zzbmxVarZza), zzbik.zza);
    }

    final /* synthetic */ String zzh() {
        return this.zzq;
    }

    final /* synthetic */ long zzi() {
        return this.zzt;
    }

    final /* synthetic */ zzbno zzj() {
        return this.zzu;
    }

    final /* synthetic */ q0 zzk() {
        return this.zzw;
    }

    final /* synthetic */ void zzl(boolean z10) {
        this.zzz = false;
    }
}