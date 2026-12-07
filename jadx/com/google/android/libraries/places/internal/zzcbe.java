package com.google.android.libraries.places.internal;

import com.google.common.annotations.e;
import com.google.common.base.b0;
import com.google.common.base.j0;
import com.google.common.base.s0;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.io.EOFException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.InetSocketAddress;
import java.net.ProtocolException;
import java.net.Socket;
import java.net.URI;
import java.security.cert.X509Certificate;
import java.util.Collections;
import java.util.Deque;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import org.apache.log4j.Priority;
import tb.h;

/* JADX INFO: compiled from: com.google.android.libraries.places:places@@5.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcbe implements zzbpr, zzcaj, zzcbq {
    static final boolean zza;
    public static final /* synthetic */ int zzd = 0;
    private static final Map zze;
    private static final Logger zzf;
    private int zzA;
    private zzcbc zzB;
    private zzbik zzC;
    private zzbng zzD;
    private boolean zzE;
    private zzbsu zzF;
    private boolean zzG;
    private boolean zzH;
    private final SocketFactory zzI;
    private SSLSocketFactory zzJ;
    private HostnameVerifier zzK;
    private Socket zzL;
    private int zzM;
    private final Deque zzN;
    private final zzcbw zzO;
    private zzbtv zzP;
    private final Runnable zzQ;
    private final int zzR;
    private final zzcaa zzS;
    private final Map zzT;
    private final zzbsv zzU;

    @h
    @e
    final zzbke zzb;

    @e
    int zzc;
    private Socket zzg;
    private SSLSession zzh;
    private final InetSocketAddress zzi;
    private final String zzj;
    private final String zzk;
    private final Random zzl;
    private final s0 zzm;
    private final int zzn;
    private final zzcda zzo;
    private zzbvt zzp;
    private zzcak zzq;
    private zzcbs zzr;
    private final Object zzs;
    private final zzbkq zzt;
    private int zzu;
    private final Map zzv;
    private final Executor zzw;
    private final zzbzh zzx;
    private final ScheduledExecutorService zzy;
    private final int zzz;

    static {
        EnumMap enumMap = new EnumMap(zzcck.class);
        zzcck zzcckVar = zzcck.NO_ERROR;
        zzbng zzbngVar = zzbng.zzh;
        enumMap.put(zzcckVar, zzbngVar.zze("No error: A GRPC status of OK should have been sent"));
        enumMap.put(zzcck.PROTOCOL_ERROR, zzbngVar.zze("Protocol error"));
        enumMap.put(zzcck.INTERNAL_ERROR, zzbngVar.zze("Internal error"));
        enumMap.put(zzcck.FLOW_CONTROL_ERROR, zzbngVar.zze("Flow control error"));
        enumMap.put(zzcck.STREAM_CLOSED, zzbngVar.zze("Stream closed"));
        enumMap.put(zzcck.FRAME_TOO_LARGE, zzbngVar.zze("Frame too large"));
        enumMap.put(zzcck.REFUSED_STREAM, zzbng.zzi.zze("Refused stream"));
        enumMap.put(zzcck.CANCEL, zzbng.zzb.zze("Cancelled"));
        enumMap.put(zzcck.COMPRESSION_ERROR, zzbngVar.zze("Compression error"));
        enumMap.put(zzcck.CONNECT_ERROR, zzbngVar.zze("Connect error"));
        enumMap.put(zzcck.ENHANCE_YOUR_CALM, zzbng.zzf.zze("Enhance your calm"));
        enumMap.put(zzcck.INADEQUATE_SECURITY, zzbng.zze.zze("Inadequate security"));
        zze = Collections.unmodifiableMap(enumMap);
        zzf = Logger.getLogger(zzcbe.class.getName());
        zza = zzbsq.zzj("GRPC_ENABLE_PER_RPC_AUTHORITY_CHECK", false);
        try {
            Class.forName("javax.net.ssl.X509ExtendedTrustManager").getMethod("checkServerTrusted", X509Certificate[].class, String.class, Socket.class);
        } catch (ClassNotFoundException | NoSuchMethodException unused) {
        }
    }

    public zzcbe(zzcar zzcarVar, InetSocketAddress inetSocketAddress, String str, @h String str2, zzbik zzbikVar, @h zzbke zzbkeVar, Runnable runnable, zzbiq zzbiqVar) {
        s0 s0Var = zzbsq.zzo;
        zzccw zzccwVar = new zzccw();
        this.zzl = new Random();
        Object obj = new Object();
        this.zzs = obj;
        this.zzv = new HashMap();
        this.zzM = 0;
        this.zzN = new LinkedList();
        this.zzT = new zzcbd(null);
        this.zzU = new zzcaw(this);
        this.zzc = Priority.WARN_INT;
        j0.F(inetSocketAddress, "address");
        this.zzi = inetSocketAddress;
        this.zzj = str;
        this.zzz = 4194304;
        this.zzn = 65535;
        Executor executor = zzcarVar.zza;
        j0.F(executor, "executor");
        this.zzw = executor;
        this.zzx = new zzbzh(zzcarVar.zza);
        ScheduledExecutorService scheduledExecutorService = zzcarVar.zzb;
        j0.F(scheduledExecutorService, "scheduledExecutorService");
        this.zzy = scheduledExecutorService;
        this.zzu = 3;
        this.zzI = SocketFactory.getDefault();
        this.zzJ = zzcarVar.zzd;
        this.zzK = zzcca.zza;
        zzcbw zzcbwVar = zzcarVar.zze;
        j0.F(zzcbwVar, "connectionSpec");
        this.zzO = zzcbwVar;
        j0.F(s0Var, "stopwatchFactory");
        this.zzm = s0Var;
        this.zzo = zzccwVar;
        StringBuilder sb2 = new StringBuilder();
        if (str2 != null) {
            sb2.append(str2);
            sb2.append(StringUtil.SPACE);
        }
        sb2.append("grpc-java-okhttp/1.76.0-SNAPSHOT");
        this.zzk = sb2.toString();
        this.zzb = zzbkeVar;
        j0.F(runnable, "tooManyPingsRunnable");
        this.zzQ = runnable;
        this.zzR = Integer.MAX_VALUE;
        this.zzS = zzcarVar.zzc.zza();
        this.zzt = zzbkq.zza(zzcbe.class, inetSocketAddress.toString());
        zzbii zzbiiVarZzb = zzbik.zzb();
        zzbiiVarZzb.zza(zzbsi.zzb, zzbikVar);
        this.zzC = zzbiiVarZzb.zzc();
        synchronized (obj) {
            new zzcax(this);
        }
    }

    private final void zzab(zzcav zzcavVar) {
        j0.h0(zzcavVar.zzy().zzJ() == -1, "StreamId already assigned");
        this.zzv.put(Integer.valueOf(this.zzu), zzcavVar);
        zzah(zzcavVar);
        zzcavVar.zzy().zzF(this.zzu);
        if (zzcavVar.zzz() == zzbmd.UNARY || zzcavVar.zzz() == zzbmd.SERVER_STREAMING) {
            zzcavVar.zzA();
        } else {
            this.zzq.zze();
        }
        int i10 = this.zzu;
        if (i10 < 2147483645) {
            this.zzu = i10 + 2;
        } else {
            this.zzu = Integer.MAX_VALUE;
            zzu(Integer.MAX_VALUE, zzcck.NO_ERROR, zzbng.zzi.zze("Stream ids exhausted"));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzac, reason: merged with bridge method [inline-methods] */
    public final boolean zzr() {
        boolean z10 = false;
        while (true) {
            Deque deque = this.zzN;
            if (deque.isEmpty() || this.zzv.size() >= this.zzM) {
                break;
            }
            zzab((zzcav) deque.poll());
            z10 = true;
        }
        return z10;
    }

    private static String zzad(zzcfk zzcfkVar) throws IOException {
        zzceu zzceuVar = new zzceu();
        while (zzcfkVar.zza(zzceuVar, 1L) != -1) {
            if (zzceuVar.zzk(zzceuVar.zzb() - 1) == 10) {
                return zzceuVar.zzq(Long.MAX_VALUE);
            }
        }
        throw new EOFException("\\n not found: ".concat(String.valueOf(zzceuVar.zzn(zzceuVar.zzb()).zzg())));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: zzae, reason: merged with bridge method [inline-methods] */
    public final void zzu(int i10, zzcck zzcckVar, zzbng zzbngVar) {
        synchronized (this.zzs) {
            try {
                if (this.zzD == null) {
                    this.zzD = zzbngVar;
                    this.zzp.zzd(zzbngVar);
                }
                if (zzcckVar != null && !this.zzE) {
                    this.zzE = true;
                    this.zzq.zzj(0, zzcckVar, new byte[0]);
                }
                Iterator it = this.zzv.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    if (((Integer) entry.getKey()).intValue() > i10) {
                        it.remove();
                        ((zzcav) entry.getValue()).zzy().zzg(zzbngVar, zzbpd.REFUSED, false, new zzbma());
                        zzag((zzcav) entry.getValue());
                    }
                }
                Deque<zzcav> deque = this.zzN;
                for (zzcav zzcavVar : deque) {
                    zzcavVar.zzy().zzg(zzbngVar, zzbpd.MISCARRIED, true, new zzbma());
                    zzag(zzcavVar);
                }
                deque.clear();
                zzaf();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private final void zzaf() {
        if (this.zzD == null || !this.zzv.isEmpty() || !this.zzN.isEmpty() || this.zzG) {
            return;
        }
        this.zzG = true;
        zzbtv zzbtvVar = this.zzP;
        if (zzbtvVar != null) {
            zzbtvVar.zzd();
        }
        zzbsu zzbsuVar = this.zzF;
        if (zzbsuVar != null) {
            zzbsuVar.zzc(zzai());
            this.zzF = null;
        }
        if (!this.zzE) {
            this.zzE = true;
            this.zzq.zzj(0, zzcck.NO_ERROR, new byte[0]);
        }
        this.zzq.close();
    }

    private final void zzag(zzcav zzcavVar) {
        if (this.zzH && this.zzN.isEmpty() && this.zzv.isEmpty()) {
            this.zzH = false;
            zzbtv zzbtvVar = this.zzP;
            if (zzbtvVar != null) {
                zzbtvVar.zzc();
            }
        }
        if (zzcavVar.zzi()) {
            this.zzU.zza(zzcavVar, false);
        }
    }

    private final void zzah(zzcav zzcavVar) {
        if (!this.zzH) {
            this.zzH = true;
            zzbtv zzbtvVar = this.zzP;
            if (zzbtvVar != null) {
                zzbtvVar.zzb();
            }
        }
        if (zzcavVar.zzi()) {
            this.zzU.zza(zzcavVar, true);
        }
    }

    private final zzbng zzai() {
        synchronized (this.zzs) {
            try {
                zzbng zzbngVar = this.zzD;
                if (zzbngVar != null) {
                    return zzbngVar;
                }
                return zzbng.zzi.zze("Connection closed");
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @e
    static zzbng zzq(zzcck zzcckVar) {
        zzbng zzbngVar = (zzbng) zze.get(zzcckVar);
        if (zzbngVar != null) {
            return zzbngVar;
        }
        zzbng zzbngVar2 = zzbng.zzc;
        int i10 = zzcckVar.zzs;
        StringBuilder sb2 = new StringBuilder(String.valueOf(i10).length() + 26);
        sb2.append("Unknown http2 error code: ");
        sb2.append(i10);
        return zzbngVar2.zze(sb2.toString());
    }

    public final String toString() {
        b0.b bVarC = b0.c(this);
        bVarC.e("logId", this.zzt.zzc());
        bVarC.f("address", this.zzi);
        return bVarC.toString();
    }

    final /* synthetic */ InetSocketAddress zzA() {
        return this.zzi;
    }

    final /* synthetic */ int zzB() {
        return this.zzn;
    }

    final /* synthetic */ zzcda zzC() {
        return this.zzo;
    }

    final /* synthetic */ zzbvt zzD() {
        return this.zzp;
    }

    final /* synthetic */ zzcak zzE() {
        return this.zzq;
    }

    final /* synthetic */ zzcbs zzF() {
        return this.zzr;
    }

    final /* synthetic */ Object zzG() {
        return this.zzs;
    }

    final /* synthetic */ Map zzH() {
        return this.zzv;
    }

    final /* synthetic */ Executor zzI() {
        return this.zzw;
    }

    final /* synthetic */ int zzJ() {
        return this.zzA;
    }

    final /* synthetic */ void zzK(int i10) {
        this.zzA = i10;
    }

    final /* synthetic */ zzcbc zzL() {
        return this.zzB;
    }

    final /* synthetic */ void zzM(zzcbc zzcbcVar) {
        this.zzB = zzcbcVar;
    }

    final /* synthetic */ zzbik zzN() {
        return this.zzC;
    }

    final /* synthetic */ void zzO(zzbik zzbikVar) {
        this.zzC = zzbikVar;
    }

    final /* synthetic */ zzbng zzP() {
        return this.zzD;
    }

    final /* synthetic */ zzbsu zzQ() {
        return this.zzF;
    }

    final /* synthetic */ void zzR(zzbsu zzbsuVar) {
        this.zzF = null;
    }

    final /* synthetic */ SocketFactory zzS() {
        return this.zzI;
    }

    final /* synthetic */ SSLSocketFactory zzT() {
        return this.zzJ;
    }

    final /* synthetic */ HostnameVerifier zzU() {
        return this.zzK;
    }

    final /* synthetic */ void zzV(Socket socket) {
        this.zzL = socket;
    }

    final /* synthetic */ void zzW(int i10) {
        this.zzM = i10;
    }

    final /* synthetic */ zzcbw zzX() {
        return this.zzO;
    }

    final /* synthetic */ zzbtv zzY() {
        return this.zzP;
    }

    final /* synthetic */ Runnable zzZ() {
        return this.zzQ;
    }

    final /* synthetic */ int zzaa() {
        return this.zzR;
    }

    @Override // com.google.android.libraries.places.internal.zzbvu
    public final Runnable zzao(zzbvt zzbvtVar) throws Throwable {
        j0.F(zzbvtVar, "listener");
        this.zzp = zzbvtVar;
        zzcai zzcaiVarZza = zzcai.zza(this.zzx, this, 10000);
        zzcag zzcagVar = new zzcag(zzcaiVarZza, this.zzo.zzb(zzcfa.zzd(zzcaiVarZza), true));
        synchronized (this.zzs) {
            try {
                zzcak zzcakVar = new zzcak(this, zzcagVar);
                this.zzq = zzcakVar;
                this.zzr = new zzcbs(this, zzcakVar);
            } catch (Throwable th) {
                th = th;
                while (true) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            }
        }
        CountDownLatch countDownLatch = new CountDownLatch(1);
        CountDownLatch countDownLatch2 = new CountDownLatch(1);
        CyclicBarrier cyclicBarrier = new CyclicBarrier(2);
        this.zzx.execute(new zzcaz(this, countDownLatch, cyclicBarrier, zzcaiVarZza, countDownLatch2));
        this.zzw.execute(new zzcba(this, cyclicBarrier, countDownLatch2));
        try {
            synchronized (this.zzs) {
                this.zzq.zzd();
                zzccz zzcczVar = new zzccz();
                zzcczVar.zza(7, 0, this.zzn);
                this.zzq.zzi(zzcczVar);
            }
            countDownLatch.countDown();
            this.zzx.execute(new zzcbb(this));
            return null;
        } catch (Throwable th3) {
            countDownLatch.countDown();
            throw th3;
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbpf
    public final /* bridge */ /* synthetic */ zzbpc zzb(zzbmf zzbmfVar, zzbma zzbmaVar, zzbio zzbioVar, zzbja[] zzbjaVarArr) {
        zzcav zzcavVar;
        j0.F(zzbmfVar, "method");
        j0.F(zzbmaVar, "headers");
        zzbzr zzbzrVarZza = zzbzr.zza(zzbjaVarArr, this.zzC, zzbmaVar);
        Object obj = this.zzs;
        synchronized (obj) {
            zzcavVar = new zzcav(zzbmfVar, zzbmaVar, this.zzq, this, this.zzr, obj, this.zzz, this.zzn, this.zzj, this.zzk, zzbzrVarZza, this.zzS, zzbioVar, false);
        }
        return zzcavVar;
    }

    @Override // com.google.android.libraries.places.internal.zzbkv
    public final zzbkq zzc() {
        return this.zzt;
    }

    @Override // com.google.android.libraries.places.internal.zzbvu
    public final void zzd(zzbng zzbngVar) {
        synchronized (this.zzs) {
            try {
                if (this.zzD != null) {
                    return;
                }
                this.zzD = zzbngVar;
                this.zzp.zzd(zzbngVar);
                zzaf();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbvu
    public final void zze(zzbng zzbngVar) {
        zzd(zzbngVar);
        synchronized (this.zzs) {
            try {
                Iterator it = this.zzv.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    it.remove();
                    ((zzcav) entry.getValue()).zzy().zzg(zzbngVar, zzbpd.PROCESSED, false, new zzbma());
                    zzag((zzcav) entry.getValue());
                }
                Deque<zzcav> deque = this.zzN;
                for (zzcav zzcavVar : deque) {
                    zzcavVar.zzy().zzg(zzbngVar, zzbpd.MISCARRIED, true, new zzbma());
                    zzag(zzcavVar);
                }
                deque.clear();
                zzaf();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.google.android.libraries.places.internal.zzbpr
    public final zzbik zzf() {
        return this.zzC;
    }

    @Override // com.google.android.libraries.places.internal.zzcaj
    public final void zzg(Throwable th) {
        j0.F(th, "failureCause");
        zzu(0, zzcck.INTERNAL_ERROR, zzbng.zzi.zzd(th));
    }

    final boolean zzh() {
        return this.zzJ == null;
    }

    final void zzi(zzcav zzcavVar, String str) {
        zzbng zzbngVar;
        zzbng zzbngVar2 = this.zzD;
        if (zzbngVar2 != null) {
            zzcavVar.zzy().zzg(zzbngVar2, zzbpd.MISCARRIED, true, new zzbma());
            return;
        }
        if ((this.zzL instanceof SSLSocket) && !str.equals(this.zzj)) {
            Map map = this.zzT;
            if (map.containsKey(str)) {
                zzbngVar = (zzbng) map.get(str);
            } else {
                zzbng zzbngVarZze = this.zzK.verify(str, ((SSLSocket) this.zzL).getSession()) ? zzbng.zza : zzbng.zzi.zze(String.format("HostNameVerifier verification failed for authority '%s'", str));
                if (!zzbngVarZze.zzj() && !zza) {
                    zzf.logp(Level.WARNING, "io.grpc.okhttp.OkHttpClientTransport", "verifyAuthority", String.format("HostNameVerifier verification failed for authority '%s'. This will be an error in the future.", str));
                }
                if (zzbngVarZze.zzj()) {
                    zzbngVarZze = zzbng.zzi.zze(String.format("Could not verify authority '%s' for the rpc with no X509TrustManager available", str));
                }
                map.put(str, zzbngVarZze);
                zzbngVar = zzbngVarZze;
            }
            if (!zzbngVar.zzj() && zza) {
                zzcavVar.zzy().zzg(zzbngVar, zzbpd.PROCESSED, true, new zzbma());
                return;
            }
        }
        if (this.zzv.size() < this.zzM) {
            zzab(zzcavVar);
        } else {
            this.zzN.add(zzcavVar);
            zzah(zzcavVar);
        }
    }

    final void zzj(zzcav zzcavVar) {
        this.zzN.remove(zzcavVar);
        zzag(zzcavVar);
    }

    @e
    final String zzk() {
        String str = this.zzj;
        URI uriZzb = zzbsq.zzb(str);
        return uriZzb.getHost() != null ? uriZzb.getHost() : str;
    }

    @e
    final int zzl() {
        URI uriZzb = zzbsq.zzb(this.zzj);
        return uriZzb.getPort() != -1 ? uriZzb.getPort() : this.zzi.getPort();
    }

    @Override // com.google.android.libraries.places.internal.zzcbq
    public final zzcbp[] zzm() {
        zzcbp[] zzcbpVarArr;
        synchronized (this.zzs) {
            try {
                Map map = this.zzv;
                zzcbpVarArr = new zzcbp[map.size()];
                Iterator it = map.values().iterator();
                int i10 = 0;
                while (it.hasNext()) {
                    zzcbpVarArr[i10] = ((zzcav) it.next()).zzy().zzK();
                    i10++;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zzcbpVarArr;
    }

    final void zzn(int i10, @h zzbng zzbngVar, zzbpd zzbpdVar, boolean z10, @h zzcck zzcckVar, @h zzbma zzbmaVar) {
        synchronized (this.zzs) {
            try {
                zzcav zzcavVar = (zzcav) this.zzv.remove(Integer.valueOf(i10));
                if (zzcavVar != null) {
                    if (zzcckVar != null) {
                        this.zzq.zzb(i10, zzcck.CANCEL);
                    }
                    if (zzbngVar != null) {
                        zzcau zzcauVarZzy = zzcavVar.zzy();
                        if (zzbmaVar == null) {
                            zzbmaVar = new zzbma();
                        }
                        zzcauVarZzy.zzg(zzbngVar, zzbpdVar, z10, zzbmaVar);
                    }
                    if (!zzr()) {
                        zzaf();
                    }
                    zzag(zzcavVar);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final boolean zzo(int i10) {
        boolean z10;
        synchronized (this.zzs) {
            z10 = false;
            if (i10 < this.zzu && (i10 & 1) == 1) {
                z10 = true;
            }
        }
        return z10;
    }

    final zzcav zzp(int i10) {
        zzcav zzcavVar;
        synchronized (this.zzs) {
            zzcavVar = (zzcav) this.zzv.get(Integer.valueOf(i10));
        }
        return zzcavVar;
    }

    final /* synthetic */ Socket zzs(InetSocketAddress inetSocketAddress, InetSocketAddress inetSocketAddress2, String str, String str2) throws zzbnh {
        Socket socketCreateSocket;
        int i10;
        String strSubstring;
        try {
            socketCreateSocket = inetSocketAddress2.getAddress() != null ? this.zzI.createSocket(inetSocketAddress2.getAddress(), inetSocketAddress2.getPort()) : this.zzI.createSocket(inetSocketAddress2.getHostName(), inetSocketAddress2.getPort());
            try {
                socketCreateSocket.setTcpNoDelay(true);
                socketCreateSocket.setSoTimeout(this.zzc);
                zzcfk zzcfkVarZzb = zzcfa.zzb(socketCreateSocket);
                zzcev zzcevVarZzd = zzcfa.zzd(zzcfa.zza(socketCreateSocket));
                zzcdb zzcdbVar = new zzcdb();
                zzcdbVar.zza("https");
                zzcdbVar.zzb(inetSocketAddress.getHostName());
                zzcdbVar.zzc(inetSocketAddress.getPort());
                zzcdc zzcdcVarZze = zzcdbVar.zze();
                zzcdd zzcddVar = new zzcdd();
                zzcddVar.zza(zzcdcVarZze);
                String strZza = zzcdcVarZze.zza();
                int iZzb = zzcdcVarZze.zzb();
                StringBuilder sb2 = new StringBuilder(String.valueOf(strZza).length() + 1 + String.valueOf(iZzb).length());
                sb2.append(strZza);
                sb2.append(":");
                sb2.append(iZzb);
                zzcddVar.zzb("Host", sb2.toString());
                zzcddVar.zzb("User-Agent", this.zzk);
                if (str != null && str2 != null) {
                    try {
                        StringBuilder sb3 = new StringBuilder(str.length() + 1 + str2.length());
                        sb3.append(str);
                        sb3.append(":");
                        sb3.append(str2);
                        byte[] bytes = sb3.toString().getBytes("ISO-8859-1");
                        zzcey zzceyVar = zzcey.zza;
                        String strZzf = zzcex.zzb(bytes).zzf();
                        StringBuilder sb4 = new StringBuilder(strZzf.length() + 6);
                        sb4.append("Basic ");
                        sb4.append(strZzf);
                        zzcddVar.zzb("Proxy-Authorization", sb4.toString());
                    } catch (UnsupportedEncodingException unused) {
                        throw new AssertionError();
                    }
                }
                zzcde zzcdeVarZzc = zzcddVar.zzc();
                zzcdc zzcdcVarZza = zzcdeVarZzc.zza();
                zzcevVarZzd.zzH(String.format(Locale.US, "CONNECT %s:%d HTTP/1.1", zzcdcVarZza.zza(), Integer.valueOf(zzcdcVarZza.zzb()))).zzH("\r\n");
                int iZza = zzcdeVarZzc.zzb().zza();
                for (int i11 = 0; i11 < iZza; i11++) {
                    zzcevVarZzd.zzH(zzcdeVarZzc.zzb().zzb(i11)).zzH(": ").zzH(zzcdeVarZzc.zzb().zzc(i11)).zzH("\r\n");
                }
                zzcevVarZzd.zzH("\r\n");
                zzcevVarZzd.flush();
                String strZzad = zzad(zzcfkVarZzb);
                if (strZzad.startsWith("HTTP/1.")) {
                    i10 = 9;
                    if (strZzad.length() < 9 || strZzad.charAt(8) != ' ') {
                        throw new ProtocolException("Unexpected status line: ".concat(strZzad));
                    }
                    int iCharAt = strZzad.charAt(7) - '0';
                    if (iCharAt != 0 && iCharAt != 1) {
                        throw new ProtocolException("Unexpected status line: ".concat(strZzad));
                    }
                    zzcch zzcchVar = zzcch.HTTP_1_0;
                } else {
                    if (!strZzad.startsWith("ICY ")) {
                        throw new ProtocolException("Unexpected status line: ".concat(strZzad));
                    }
                    zzcch zzcchVar2 = zzcch.HTTP_1_0;
                    i10 = 4;
                }
                int i12 = i10 + 3;
                if (strZzad.length() < i12) {
                    throw new ProtocolException("Unexpected status line: ".concat(strZzad));
                }
                try {
                    int i13 = Integer.parseInt(strZzad.substring(i10, i12));
                    if (strZzad.length() <= i12) {
                        strSubstring = "";
                    } else {
                        if (strZzad.charAt(i12) != ' ') {
                            throw new ProtocolException("Unexpected status line: ".concat(strZzad));
                        }
                        strSubstring = strZzad.substring(i10 + 4);
                    }
                    while (!zzad(zzcfkVarZzb).equals("")) {
                    }
                    if (i13 >= 200 && i13 < 300) {
                        socketCreateSocket.setSoTimeout(0);
                        return socketCreateSocket;
                    }
                    zzceu zzceuVar = new zzceu();
                    try {
                        socketCreateSocket.shutdownOutput();
                        zzcfkVarZzb.zza(zzceuVar, 1024L);
                    } catch (IOException e10) {
                        String string = e10.toString();
                        StringBuilder sb5 = new StringBuilder(String.valueOf(string).length() + 21);
                        sb5.append("Unable to read body: ");
                        sb5.append(string);
                        zzceuVar.zzv(sb5.toString());
                    }
                    try {
                        socketCreateSocket.close();
                    } catch (IOException unused2) {
                    }
                    throw new zzbnh(zzbng.zzi.zze(String.format(Locale.US, "Response returned from proxy was not successful (expected 2xx, got %d %s). Response body:\n%s", Integer.valueOf(i13), strSubstring, zzceuVar.zzo())), null);
                } catch (NumberFormatException unused3) {
                    throw new ProtocolException("Unexpected status line: ".concat(strZzad));
                }
            } catch (IOException e11) {
                e = e11;
                if (socketCreateSocket != null) {
                    zzbsq.zzh(socketCreateSocket);
                }
                throw new zzbnh(zzbng.zzi.zze("Failed trying to connect with proxy").zzd(e), null);
            }
        } catch (IOException e12) {
            e = e12;
            socketCreateSocket = null;
        }
    }

    final /* synthetic */ void zzt(zzcck zzcckVar, String str) {
        zzu(0, zzcckVar, zzq(zzcckVar).zzf(str));
    }

    final /* synthetic */ Socket zzw() {
        return this.zzg;
    }

    final /* synthetic */ void zzx(Socket socket) {
        this.zzg = socket;
    }

    final /* synthetic */ SSLSession zzy() {
        return this.zzh;
    }

    final /* synthetic */ void zzz(SSLSession sSLSession) {
        this.zzh = sSLSession;
    }
}