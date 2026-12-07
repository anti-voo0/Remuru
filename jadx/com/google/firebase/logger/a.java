package com.google.firebase.logger;

import android.util.Log;
import androidx.annotation.m1;
import androidx.camera.camera2.internal.q2;
import com.hivemq.client.internal.shaded.io.netty.util.internal.StringUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import qd.l;
import qd.m;

/* JADX INFO: compiled from: Logger.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b!\b&\u0018\u0000 02\u00020\u0001:\u0004!%\u00190B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ=\u0010\u0011\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0012\b\u0002\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00022\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\f\"\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0013\u0010\u0014J#\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0016\u0010\u0017J;\u0010\u0018\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00022\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\f\"\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0018\u0010\u0014J#\u0010\u0019\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u0019\u0010\u0017J;\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00022\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\f\"\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u001a\u0010\u0014J#\u0010\u001b\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u001b\u0010\u0017J;\u0010\u001c\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00022\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\f\"\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u001c\u0010\u0014J#\u0010\u001d\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u001d\u0010\u0017J;\u0010\u001e\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00022\u0016\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\f\"\u0004\u0018\u00010\u00012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u001e\u0010\u0014J#\u0010\u001f\u001a\u00020\u00102\u0006\u0010\u0015\u001a\u00020\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0007¢\u0006\u0004\b\u001f\u0010\u0017J;\u0010 \u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0010\u0010\r\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00010\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH&¢\u0006\u0004\b \u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\"\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\"\u0010\u0007\u001a\u00020\u00068\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/¨\u00061"}, d2 = {"Lcom/google/firebase/logger/a;", "", "", "tag", "", "enabled", "Lcom/google/firebase/logger/a$d;", "minLevel", "<init>", "(Ljava/lang/String;ZLcom/google/firebase/logger/a$d;)V", "level", "format", "", "args", "", "throwable", "", "y", "(Lcom/google/firebase/logger/a$d;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)I", "G", "(Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)I", "msg", "E", "(Ljava/lang/String;Ljava/lang/Throwable;)I", "e", "c", "u", "s", "M", "K", "k", "i", "x", "a", "Ljava/lang/String;", "q", "()Ljava/lang/String;", "b", "Z", "n", "()Z", "A", "(Z)V", "Lcom/google/firebase/logger/a$d;", "p", "()Lcom/google/firebase/logger/a$d;", "B", "(Lcom/google/firebase/logger/a$d;)V", "d", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,196:1\n26#2:197\n*S KotlinDebug\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger\n*L\n78#1:197\n*E\n"})
public abstract class a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    @l
    public static final b f89573d = new b();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @l
    private static final ConcurrentHashMap<String, a> f89574e = new ConcurrentHashMap<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @l
    private final String f89575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f89576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    @l
    private d f89577c;

    /* JADX INFO: renamed from: com.google.firebase.logger.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0012\u001a\u00020\u00112\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0010\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/google/firebase/logger/a$a;", "Lcom/google/firebase/logger/a;", "", "tag", "", "enabled", "Lcom/google/firebase/logger/a$d;", "minLevel", "<init>", "(Ljava/lang/String;ZLcom/google/firebase/logger/a$d;)V", "level", "format", "", "", "args", "", "throwable", "", "x", "(Lcom/google/firebase/logger/a$d;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)I", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$AndroidLogger\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1#2:197\n*E\n"})
    private static final class C0962a extends a {

        /* JADX INFO: renamed from: com.google.firebase.logger.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Logger.kt */
        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        public /* synthetic */ class C0963a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f89578a;

            static {
                int[] iArr = new int[d.values().length];
                try {
                    iArr[d.VERBOSE.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[d.DEBUG.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[d.INFO.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[d.WARN.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[d.ERROR.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f89578a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0962a(@l String tag, boolean z10, @l d minLevel) {
            super(tag, z10, minLevel, null);
            Intrinsics.p(tag, "tag");
            Intrinsics.p(minLevel, "minLevel");
        }

        @Override // com.google.firebase.logger.a
        public int x(@l d level, @l String format, @l Object[] args, @m Throwable th) {
            Intrinsics.p(level, "level");
            Intrinsics.p(format, "format");
            Intrinsics.p(args, "args");
            if (args.length != 0) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
                Object[] objArrCopyOf = Arrays.copyOf(args, args.length);
                format = String.format(format, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            }
            int i10 = C0963a.f89578a[level.ordinal()];
            if (i10 == 1) {
                String strQ = q();
                return th != null ? Log.v(strQ, format, th) : Log.v(strQ, format);
            }
            if (i10 == 2) {
                String strQ2 = q();
                return th != null ? Log.d(strQ2, format, th) : Log.d(strQ2, format);
            }
            if (i10 == 3) {
                String strQ3 = q();
                return th != null ? Log.i(strQ3, format, th) : Log.i(strQ3, format);
            }
            if (i10 == 4) {
                String strQ4 = q();
                return th != null ? Log.w(strQ4, format, th) : Log.w(strQ4, format);
            }
            if (i10 != 5) {
                throw new NoWhenBranchMatchedException();
            }
            String strQ5 = q();
            return th != null ? Log.e(strQ5, format, th) : Log.e(strQ5, format);
        }
    }

    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH\u0007¢\u0006\u0004\b\u000e\u0010\u000fR \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\n0\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Lcom/google/firebase/logger/a$b;", "", "<init>", "()V", "", "tag", "", "enabled", "Lcom/google/firebase/logger/a$d;", "minLevel", "Lcom/google/firebase/logger/a;", "a", "(Ljava/lang/String;ZLcom/google/firebase/logger/a$d;)Lcom/google/firebase/logger/a;", "Lcom/google/firebase/logger/a$c;", "c", "(Ljava/lang/String;ZLcom/google/firebase/logger/a$d;)Lcom/google/firebase/logger/a$c;", "Ljava/util/concurrent/ConcurrentHashMap;", "loggers", "Ljava/util/concurrent/ConcurrentHashMap;", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$Companion\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n73#2,2:197\n1#3:199\n*S KotlinDebug\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$Companion\n*L\n180#1:197,2\n180#1:199\n*E\n"})
    public static final class b {
        private b() {
        }

        public static /* synthetic */ a b(b bVar, String str, boolean z10, d dVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            if ((i10 & 4) != 0) {
                dVar = d.INFO;
            }
            return bVar.a(str, z10, dVar);
        }

        public static /* synthetic */ c d(b bVar, String str, boolean z10, d dVar, int i10, Object obj) {
            if ((i10 & 2) != 0) {
                z10 = true;
            }
            if ((i10 & 4) != 0) {
                dVar = d.DEBUG;
            }
            return bVar.c(str, z10, dVar);
        }

        @JvmStatic
        @l
        public final a a(@l String tag, boolean z10, @l d minLevel) {
            Object objPutIfAbsent;
            Intrinsics.p(tag, "tag");
            Intrinsics.p(minLevel, "minLevel");
            ConcurrentHashMap concurrentHashMap = a.f89574e;
            Object c0962a = concurrentHashMap.get(tag);
            if (c0962a == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(tag, (c0962a = new C0962a(tag, z10, minLevel)))) != null) {
                c0962a = objPutIfAbsent;
            }
            return (a) c0962a;
        }

        @JvmStatic
        @l
        @m1
        public final c c(@l String tag, boolean z10, @l d minLevel) {
            Intrinsics.p(tag, "tag");
            Intrinsics.p(minLevel, "minLevel");
            c cVar = new c(tag, z10, minLevel);
            a.f89574e.put(tag, cVar);
            return cVar;
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ;\u0010\u0011\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0010\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J;\u0010\u0014\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00022\u0010\u0010\u000e\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\r0\f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001e\u001a\u00020\u00042\u0012\u0010\u001d\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00040\u001cH\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"¨\u0006$"}, d2 = {"Lcom/google/firebase/logger/a$c;", "Lcom/google/firebase/logger/a;", "", "tag", "", "enabled", "Lcom/google/firebase/logger/a$d;", "minLevel", "<init>", "(Ljava/lang/String;ZLcom/google/firebase/logger/a$d;)V", "level", "format", "", "", "args", "", "throwable", "S", "(Lcom/google/firebase/logger/a$d;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)Ljava/lang/String;", "", "x", "(Lcom/google/firebase/logger/a$d;Ljava/lang/String;[Ljava/lang/Object;Ljava/lang/Throwable;)I", "", "P", "()V", "message", "Q", "(Ljava/lang/String;)Z", "Lkotlin/Function1;", "predicate", "R", "(Lkotlin/jvm/functions/Function1;)Z", "", "f", "Ljava/util/List;", "record", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
    @m1
    @SourceDebugExtension({"SMAP\nLogger.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$FakeLogger\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,196:1\n1747#2,3:197\n1747#2,3:200\n1#3:203\n*S KotlinDebug\n*F\n+ 1 Logger.kt\ncom/google/firebase/logger/Logger$FakeLogger\n*L\n144#1:197,3\n148#1:200,3\n*E\n"})
    public static final class c extends a {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        @l
        private final List<String> f89579f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(@l String tag, boolean z10, @l d minLevel) {
            super(tag, z10, minLevel, null);
            Intrinsics.p(tag, "tag");
            Intrinsics.p(minLevel, "minLevel");
            this.f89579f = new ArrayList();
        }

        private final String S(d dVar, String str, Object[] objArr, Throwable th) {
            if (objArr.length != 0) {
                StringCompanionObject stringCompanionObject = StringCompanionObject.f108349a;
                Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                str = String.format(str, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length));
            }
            if (th != null) {
                String str2 = dVar + StringUtil.SPACE + str + StringUtil.SPACE + Log.getStackTraceString(th);
                if (str2 != null) {
                    return str2;
                }
            }
            return dVar + StringUtil.SPACE + str;
        }

        @m1
        public final void P() {
            this.f89579f.clear();
        }

        @m1
        public final boolean Q(@l String message) {
            Intrinsics.p(message, "message");
            List<String> list = this.f89579f;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (StringsKt.n3((String) it.next(), message, false, 2, null)) {
                    return true;
                }
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @m1
        public final boolean R(@l Function1<? super String, Boolean> predicate) {
            Intrinsics.p(predicate, "predicate");
            List<String> list = this.f89579f;
            if ((list instanceof Collection) && list.isEmpty()) {
                return false;
            }
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (predicate.invoke(it.next()).booleanValue()) {
                    return true;
                }
            }
            return false;
        }

        @Override // com.google.firebase.logger.a
        public int x(@l d level, @l String format, @l Object[] args, @m Throwable th) {
            Intrinsics.p(level, "level");
            Intrinsics.p(format, "format");
            Intrinsics.p(args, "args");
            String strS = S(level, format, args, th);
            System.out.println((Object) q2.a("Log: ", strS));
            this.f89579f.add(strS);
            return strS.length();
        }
    }

    /* JADX INFO: compiled from: Logger.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000e"}, d2 = {"Lcom/google/firebase/logger/a$d;", "", "", "priority", "<init>", "(Ljava/lang/String;II)V", "I", "b", "()I", "VERBOSE", "DEBUG", "INFO", "WARN", "ERROR", "com.google.firebase-firebase-common"}, k = 1, mv = {1, 8, 0}, xi = 48)
    public enum d {
        VERBOSE(2),
        DEBUG(3),
        INFO(4),
        WARN(5),
        ERROR(6);

        private final int priority;

        d(int i10) {
            this.priority = i10;
        }

        public final int b() {
            return this.priority;
        }
    }

    public /* synthetic */ a(String str, boolean z10, d dVar, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, z10, dVar);
    }

    @JvmStatic
    @l
    @m1
    public static final c C(@l String str, boolean z10, @l d dVar) {
        return f89573d.c(str, z10, dVar);
    }

    public static /* synthetic */ int H(a aVar, String str, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: verbose");
        }
        if ((i10 & 2) != 0) {
            th = null;
        }
        return aVar.E(str, th);
    }

    public static /* synthetic */ int I(a aVar, String str, Object[] objArr, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: verbose");
        }
        if ((i10 & 4) != 0) {
            th = null;
        }
        return aVar.G(str, objArr, th);
    }

    public static /* synthetic */ int N(a aVar, String str, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: warn");
        }
        if ((i10 & 2) != 0) {
            th = null;
        }
        return aVar.K(str, th);
    }

    public static /* synthetic */ int O(a aVar, String str, Object[] objArr, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: warn");
        }
        if ((i10 & 4) != 0) {
            th = null;
        }
        return aVar.M(str, objArr, th);
    }

    public static /* synthetic */ int f(a aVar, String str, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debug");
        }
        if ((i10 & 2) != 0) {
            th = null;
        }
        return aVar.c(str, th);
    }

    public static /* synthetic */ int g(a aVar, String str, Object[] objArr, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: debug");
        }
        if ((i10 & 4) != 0) {
            th = null;
        }
        return aVar.e(str, objArr, th);
    }

    public static /* synthetic */ int l(a aVar, String str, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
        }
        if ((i10 & 2) != 0) {
            th = null;
        }
        return aVar.i(str, th);
    }

    public static /* synthetic */ int m(a aVar, String str, Object[] objArr, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: error");
        }
        if ((i10 & 4) != 0) {
            th = null;
        }
        return aVar.k(str, objArr, th);
    }

    @JvmStatic
    @l
    public static final a o(@l String str, boolean z10, @l d dVar) {
        return f89573d.a(str, z10, dVar);
    }

    public static /* synthetic */ int v(a aVar, String str, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: info");
        }
        if ((i10 & 2) != 0) {
            th = null;
        }
        return aVar.s(str, th);
    }

    public static /* synthetic */ int w(a aVar, String str, Object[] objArr, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: info");
        }
        if ((i10 & 4) != 0) {
            th = null;
        }
        return aVar.u(str, objArr, th);
    }

    private final int y(d dVar, String str, Object[] objArr, Throwable th) {
        if (!this.f89576b) {
            return 0;
        }
        if (this.f89577c.b() <= dVar.b() || Log.isLoggable(this.f89575a, dVar.b())) {
            return x(dVar, str, objArr, th);
        }
        return 0;
    }

    static /* synthetic */ int z(a aVar, d dVar, String str, Object[] objArr, Throwable th, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: logIfAble");
        }
        if ((i10 & 4) != 0) {
            objArr = new Object[0];
        }
        return aVar.y(dVar, str, objArr, th);
    }

    public final void A(boolean z10) {
        this.f89576b = z10;
    }

    public final void B(@l d dVar) {
        Intrinsics.p(dVar, "<set-?>");
        this.f89577c = dVar;
    }

    @JvmOverloads
    public final int D(@l String msg) {
        Intrinsics.p(msg, "msg");
        return H(this, msg, null, 2, null);
    }

    @JvmOverloads
    public final int E(@l String msg, @m Throwable th) {
        Intrinsics.p(msg, "msg");
        return z(this, d.VERBOSE, msg, null, th, 4, null);
    }

    @JvmOverloads
    public final int F(@l String format, @l Object... args) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return I(this, format, args, null, 4, null);
    }

    @JvmOverloads
    public final int G(@l String format, @l Object[] args, @m Throwable th) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return y(d.VERBOSE, format, args, th);
    }

    @JvmOverloads
    public final int J(@l String msg) {
        Intrinsics.p(msg, "msg");
        return N(this, msg, null, 2, null);
    }

    @JvmOverloads
    public final int K(@l String msg, @m Throwable th) {
        Intrinsics.p(msg, "msg");
        return z(this, d.WARN, msg, null, th, 4, null);
    }

    @JvmOverloads
    public final int L(@l String format, @l Object... args) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return O(this, format, args, null, 4, null);
    }

    @JvmOverloads
    public final int M(@l String format, @l Object[] args, @m Throwable th) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return y(d.WARN, format, args, th);
    }

    @JvmOverloads
    public final int b(@l String msg) {
        Intrinsics.p(msg, "msg");
        return f(this, msg, null, 2, null);
    }

    @JvmOverloads
    public final int c(@l String msg, @m Throwable th) {
        Intrinsics.p(msg, "msg");
        return z(this, d.DEBUG, msg, null, th, 4, null);
    }

    @JvmOverloads
    public final int d(@l String format, @l Object... args) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return g(this, format, args, null, 4, null);
    }

    @JvmOverloads
    public final int e(@l String format, @l Object[] args, @m Throwable th) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return y(d.DEBUG, format, args, th);
    }

    @JvmOverloads
    public final int h(@l String msg) {
        Intrinsics.p(msg, "msg");
        return l(this, msg, null, 2, null);
    }

    @JvmOverloads
    public final int i(@l String msg, @m Throwable th) {
        Intrinsics.p(msg, "msg");
        return z(this, d.ERROR, msg, null, th, 4, null);
    }

    @JvmOverloads
    public final int j(@l String format, @l Object... args) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return m(this, format, args, null, 4, null);
    }

    @JvmOverloads
    public final int k(@l String format, @l Object[] args, @m Throwable th) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return y(d.ERROR, format, args, th);
    }

    public final boolean n() {
        return this.f89576b;
    }

    @l
    public final d p() {
        return this.f89577c;
    }

    @l
    public final String q() {
        return this.f89575a;
    }

    @JvmOverloads
    public final int r(@l String msg) {
        Intrinsics.p(msg, "msg");
        return v(this, msg, null, 2, null);
    }

    @JvmOverloads
    public final int s(@l String msg, @m Throwable th) {
        Intrinsics.p(msg, "msg");
        return z(this, d.INFO, msg, null, th, 4, null);
    }

    @JvmOverloads
    public final int t(@l String format, @l Object... args) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return w(this, format, args, null, 4, null);
    }

    @JvmOverloads
    public final int u(@l String format, @l Object[] args, @m Throwable th) {
        Intrinsics.p(format, "format");
        Intrinsics.p(args, "args");
        return y(d.INFO, format, args, th);
    }

    public abstract int x(@l d dVar, @l String str, @l Object[] objArr, @m Throwable th);

    private a(String str, boolean z10, d dVar) {
        this.f89575a = str;
        this.f89576b = z10;
        this.f89577c = dVar;
    }
}