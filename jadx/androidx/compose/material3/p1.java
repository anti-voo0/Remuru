package androidx.compose.material3;

import androidx.compose.foundation.layout.t;
import androidx.compose.ui.e;
import androidx.compose.ui.g0;
import androidx.compose.ui.layout.t2;
import androidx.compose.ui.node.g;
import androidx.profileinstaller.n;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.math.MathKt;

/* JADX INFO: compiled from: AppBar.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000â\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\u001a\u0081\u0001\u0010\u0011\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u001a\u008b\u0001\u0010\u0015\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0081\u0001\u0010\u0017\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0017\u0010\u0012\u001a\u008b\u0001\u0010\u0018\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u0018\u0010\u0016\u001a¨\u0001\u0010\u001c\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u0011\u0010\u0019\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0081\u0001\u0010\u001e\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b\u001e\u0010\u0012\u001a\u0095\u0001\u0010 \u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b \u0010!\u001a¶\u0001\u0010\"\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b\"\u0010#\u001a\u0081\u0001\u0010$\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b$\u0010\u0012\u001a\u0095\u0001\u0010%\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0007¢\u0006\u0004\b%\u0010!\u001a¶\u0001\u0010&\u001a\u00020\u00012\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0015\b\u0002\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b&\u0010#\u001aà\u0001\u0010+\u001a\u00020\u00012&\u0010\u0003\u001a\"\u0012\u0013\u0012\u00110'¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042*\b\u0002\u0010\u0019\u001a$\u0012\u0013\u0012\u00110'¢\u0006\f\b(\u0012\b\b)\u0012\u0004\b\b(*\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0007¢\u0006\u0002\b\u00022\u0013\b\u0002\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001e\b\u0002\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\u001b\u001a\u00020\u001a2\b\b\u0002\u0010\u001f\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0001¢\u0006\u0004\b+\u0010,\u001a\u0080\u0001\u00104\u001a\u00020\u00012\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0015\b\u0002\u0010-\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.2\b\b\u0002\u00101\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002022\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0007¢\u0006\u0004\b4\u00105\u001a\u008c\u0001\u00107\u001a\u00020\u00012\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0015\b\u0002\u0010-\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.2\b\b\u0002\u00101\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002022\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u000106H\u0007¢\u0006\u0004\b7\u00108\u001ai\u0010:\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.2\b\b\u0002\u00101\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002022\b\b\u0002\u0010\f\u001a\u00020\u000b2\u001c\u00109\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b:\u0010;\u001au\u0010<\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.2\b\b\u0002\u00101\u001a\u00020\u00132\b\b\u0002\u00103\u001a\u0002022\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u0001062\u001c\u00109\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\tH\u0007¢\u0006\u0004\b<\u0010=\u001a\u007f\u0010@\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010/\u001a\u00020.2\b\b\u0002\u00100\u001a\u00020.2\b\b\u0002\u00103\u001a\u0002022\b\b\u0002\u0010?\u001a\u00020>2\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u0001062\u001c\u00109\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\tH\u0001¢\u0006\u0004\b@\u0010A\u001ay\u0010C\u001a\u00020\u00012\u0006\u0010B\u001a\u00020\u00132\u0006\u0010?\u001a\u00020>2\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010/\u001a\u00020.2\u0006\u00100\u001a\u00020.2\u0006\u00101\u001a\u00020\u00132\u0006\u00103\u001a\u0002022\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u0010\u001a\u0004\u0018\u0001062\u001c\u00109\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\tH\u0003¢\u0006\u0004\bC\u0010D\u001a-\u0010J\u001a\u00020I2\b\b\u0002\u0010F\u001a\u00020E2\b\b\u0002\u0010G\u001a\u00020E2\b\b\u0002\u0010H\u001a\u00020EH\u0007¢\u0006\u0004\bJ\u0010K\u001a-\u0010M\u001a\u00020L2\b\b\u0002\u0010F\u001a\u00020E2\b\b\u0002\u0010G\u001a\u00020E2\b\b\u0002\u0010H\u001a\u00020EH\u0007¢\u0006\u0004\bM\u0010N\u001a'\u0010O\u001a\u00020L2\u0006\u0010F\u001a\u00020E2\u0006\u0010G\u001a\u00020E2\u0006\u0010H\u001a\u00020EH\u0007¢\u0006\u0004\bO\u0010P\u001a@\u0010X\u001a\u00020W2\u0006\u0010Q\u001a\u00020L2\u0006\u0010R\u001a\u00020E2\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010S2\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010UH\u0082@¢\u0006\u0004\bX\u0010Y\u001a¬\u0001\u0010]\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u0006\u0010[\u001a\u00020Z2\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0006\u0010\\\u001a\u00020Z2\u0006\u0010\u001b\u001a\u00020\u001a2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\b]\u0010^\u001aô\u0001\u0010d\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u0006\u0010[\u001a\u00020Z2\u0006\u0010_\u001a\u00020\u00132\u0011\u0010`\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u0006\u0010a\u001a\u00020Z2\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0006\u0010\\\u001a\u00020Z2\u0013\u0010b\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0006\u0010c\u001a\u00020Z2\u0006\u0010\u001b\u001a\u00020\u001a2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u001c\u0010\n\u001a\u0018\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00010\u0007¢\u0006\u0002\b\u0002¢\u0006\u0002\b\t2\u0006\u0010\u001f\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0003¢\u0006\u0004\bd\u0010e\u001a\u001d\u0010f\u001a\u00020\u0004*\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0002¢\u0006\u0004\bf\u0010g\u001aÓ\u0001\u0010t\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010i\u001a\u00020h2\u0006\u0010j\u001a\u00020.2\u0006\u0010k\u001a\u00020.2\u0006\u0010l\u001a\u00020.2\u0006\u0010m\u001a\u00020.2\u0011\u0010\u0003\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u0006\u0010[\u001a\u00020Z2\u0013\u0010\u0019\u001a\u000f\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u0000¢\u0006\u0002\b\u00022\u0006\u0010\\\u001a\u00020Z2\f\u0010n\u001a\b\u0012\u0004\u0012\u00020E0\u00002\u0006\u0010p\u001a\u00020o2\u0006\u0010\u001b\u001a\u00020\u001a2\u0006\u0010_\u001a\u00020q2\u0006\u0010r\u001a\u00020'2\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u0011\u0010\n\u001a\r\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0002\b\u00022\u0006\u0010s\u001a\u00020\u0013H\u0003¢\u0006\u0004\bt\u0010u\u001a@\u0010v\u001a\u00020W2\u0006\u0010Q\u001a\u00020I2\u0006\u0010R\u001a\u00020E2\u000e\u0010T\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010S2\u000e\u0010V\u001a\n\u0012\u0004\u0012\u00020E\u0018\u00010UH\u0082@¢\u0006\u0004\bv\u0010w\u001a\u0015\u0010y\u001a\b\u0012\u0004\u0012\u00020'0xH\u0003¢\u0006\u0004\by\u0010z\"\u0014\u0010}\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b{\u0010|\"\u001c\u0010\u0081\u0001\u001a\u00020\u00138\u0000X\u0080\u0004¢\u0006\r\n\u0004\b~\u0010|\u001a\u0005\b\u007f\u0010\u0080\u0001\"\u0016\u0010\u0083\u0001\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0082\u0001\u0010|\"\u0016\u0010\u0085\u0001\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u0084\u0001\u0010|\"/\u0010\u008e\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u0086\u00018\u0000X\u0080\u0004¢\u0006\u0018\n\u0006\b\u0088\u0001\u0010\u0089\u0001\u0012\u0006\b\u008c\u0001\u0010\u008d\u0001\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"/\u0010\u0093\u0001\u001a\n\u0012\u0005\u0012\u00030\u008f\u00010\u0086\u00018\u0000X\u0080\u0004¢\u0006\u0018\n\u0006\b\u0090\u0001\u0010\u0089\u0001\u0012\u0006\b\u0092\u0001\u0010\u008d\u0001\u001a\u0006\b\u0091\u0001\u0010\u008b\u0001\" \u0010\u0099\u0001\u001a\u00030\u0094\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\b\u0095\u0001\u0010\u0096\u0001\u001a\u0006\b\u0097\u0001\u0010\u0098\u0001\"\u0016\u0010\u009b\u0001\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009a\u0001\u0010|\"\u0016\u0010\u009d\u0001\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009c\u0001\u0010|\"\u0016\u0010\u009f\u0001\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b\u009e\u0001\u0010|\"\u0016\u0010¡\u0001\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0007\n\u0005\b \u0001\u0010|¨\u0006£\u0001²\u0006\r\u0010¢\u0001\u001a\u00020'8\nX\u008a\u0084\u0002"}, d2 = {"Lkotlin/Function0;", "", "Landroidx/compose/runtime/q;", "title", "Landroidx/compose/ui/g0;", "modifier", "navigationIcon", "Lkotlin/Function1;", "Landroidx/compose/foundation/layout/f9;", "Lkotlin/ExtensionFunctionType;", "actions", "Landroidx/compose/foundation/layout/qa;", "windowInsets", "Landroidx/compose/material3/v90;", "colors", "Landroidx/compose/material3/da0;", "scrollBehavior", "w0", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/ui/unit/i;", "expandedHeight", "y0", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Landroidx/compose/runtime/h0;II)V", "a0", "c0", "subtitle", "Landroidx/compose/ui/e$b;", "titleHorizontalAlignment", "z0", "(Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/e$b;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Landroidx/compose/runtime/h0;II)V", "q0", "collapsedHeight", "s0", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Landroidx/compose/runtime/h0;II)V", "o0", "(Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/e$b;FFLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Landroidx/compose/runtime/h0;III)V", "i0", "k0", "g0", "", "Lkotlin/ParameterName;", "name", "expanded", "I0", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/e$b;FFLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Landroidx/compose/runtime/h0;III)V", "floatingActionButton", "Landroidx/compose/ui/graphics/h2;", "containerColor", "contentColor", "tonalElevation", "Landroidx/compose/foundation/layout/g8;", "contentPadding", "M", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/material3/r2;", "O", "(Lkotlin/jvm/functions/Function3;Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/r2;Landroidx/compose/runtime/h0;II)V", "content", "L", "(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "N", "(Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/r2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "Landroidx/compose/foundation/layout/t$e;", "horizontalArrangement", "e0", "(Landroidx/compose/ui/g0;JJLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/t$e;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/r2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "containerHeight", "P", "(FLandroidx/compose/foundation/layout/t$e;Landroidx/compose/ui/g0;JJFLandroidx/compose/foundation/layout/g8;Landroidx/compose/foundation/layout/qa;Landroidx/compose/material3/r2;Lkotlin/jvm/functions/Function3;Landroidx/compose/runtime/h0;II)V", "", "initialHeightOffsetLimit", "initialHeightOffset", "initialContentOffset", "Landroidx/compose/material3/ga0;", "e1", "(FFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/ga0;", "Landroidx/compose/material3/u2;", "c1", "(FFFLandroidx/compose/runtime/h0;II)Landroidx/compose/material3/u2;", "V", "(FFF)Landroidx/compose/material3/u2;", "state", "velocity", "Landroidx/compose/animation/core/g0;", "flingAnimationSpec", "Landroidx/compose/animation/core/n;", "snapAnimationSpec", "Landroidx/compose/ui/unit/d0;", "k1", "(Landroidx/compose/material3/u2;FLandroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/ui/text/v4;", "titleTextStyle", "subtitleTextStyle", "u0", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/e$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Landroidx/compose/runtime/h0;III)V", "titleBottomPadding", "smallTitle", "smallTitleTextStyle", "smallSubtitle", "smallSubtitleTextStyle", "J0", "(Landroidx/compose/ui/g0;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;FLkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Landroidx/compose/ui/e$b;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function3;FFLandroidx/compose/foundation/layout/qa;Landroidx/compose/material3/v90;Landroidx/compose/material3/da0;Landroidx/compose/runtime/h0;III)V", "U0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/da0;)Landroidx/compose/ui/g0;", "Landroidx/compose/material3/internal/o2;", "scrolledOffset", "navigationIconContentColor", "titleContentColor", "subtitleContentColor", "actionIconContentColor", "titleAlpha", "Landroidx/compose/foundation/layout/t$n;", "titleVerticalArrangement", "", "hideTitleSemantics", "height", "A0", "(Landroidx/compose/ui/g0;Landroidx/compose/material3/internal/o2;JJJJLkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/text/v4;Lkotlin/jvm/functions/Function0;Landroidx/compose/foundation/layout/t$n;Landroidx/compose/ui/e$b;IZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;FLandroidx/compose/runtime/h0;II)V", "h1", "(Landroidx/compose/material3/ga0;FLandroidx/compose/animation/core/g0;Landroidx/compose/animation/core/n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/compose/runtime/d9;", "g1", "(Landroidx/compose/runtime/h0;I)Landroidx/compose/runtime/d9;", "a", "F", "BottomAppBarHorizontalPadding", "b", "W0", "()F", "BottomAppBarVerticalPadding", "c", "FABHorizontalPadding", "d", "FABVerticalPadding", "Landroidx/compose/runtime/g6;", "Landroidx/compose/material3/hy;", "e", "Landroidx/compose/runtime/g6;", "X0", "()Landroidx/compose/runtime/g6;", "Y0", "()V", "LocalSingleRowTopAppBarOverride", "Landroidx/compose/material3/ia0;", "f", "Z0", "a1", "LocalTwoRowsTopAppBarOverride", "Landroidx/compose/animation/core/e0;", "g", "Landroidx/compose/animation/core/e0;", "b1", "()Landroidx/compose/animation/core/e0;", "TopTitleAlphaEasing", "h", "MediumTitleBottomPadding", "i", "LargeTitleBottomPadding", "j", "TopAppBarHorizontalPadding", "k", "TopAppBarTitleInset", "touchExplorationServiceEnabled", "material3"}, k = 2, mv = {2, 0, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/AppBarKt\n+ 2 Dp.kt\nandroidx/compose/ui/unit/DpKt\n+ 3 MathHelpers.kt\nandroidx/compose/ui/util/MathHelpersKt\n+ 4 Composer.kt\nandroidx/compose/runtime/ComposerKt\n+ 5 CompositionLocal.kt\nandroidx/compose/runtime/CompositionLocal\n+ 6 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 7 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 8 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 9 Composer.kt\nandroidx/compose/runtime/Updater\n+ 10 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n+ 11 Column.kt\nandroidx/compose/foundation/layout/ColumnKt\n+ 12 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n+ 13 IntSize.kt\nandroidx/compose/ui/unit/IntSize\n+ 14 InlineClassHelper.kt\nandroidx/compose/ui/util/InlineClassHelperKt\n+ 15 Dp.kt\nandroidx/compose/ui/unit/Dp\n*L\n1#1,3517:1\n113#2:3518\n166#2:3519\n97#2:3521\n113#2:3522\n113#2:3783\n113#2:3785\n113#2:3787\n113#2:3789\n113#2:3791\n113#2:3792\n113#2:3793\n113#2:3794\n139#3:3520\n1282#4,6:3523\n1282#4,6:3529\n1282#4,6:3535\n1282#4,6:3541\n1282#4,6:3547\n1282#4,6:3556\n1282#4,6:3630\n1282#4,6:3636\n1282#4,6:3683\n1282#4,6:3689\n75#5:3553\n75#5:3555\n1#6:3554\n79#7,6:3562\n86#7,3:3577\n89#7,2:3586\n79#7,6:3599\n86#7,3:3614\n89#7,2:3623\n93#7:3628\n79#7,6:3652\n86#7,3:3667\n89#7,2:3676\n93#7:3681\n79#7,6:3705\n86#7,3:3720\n89#7,2:3729\n93#7:3734\n79#7,6:3746\n86#7,3:3761\n89#7,2:3770\n93#7:3775\n93#7:3779\n347#8,9:3568\n356#8:3588\n347#8,9:3605\n356#8,3:3625\n347#8,9:3658\n356#8,3:3678\n347#8,9:3711\n356#8,3:3731\n347#8,9:3752\n356#8,3:3772\n357#8,2:3777\n4206#9,6:3580\n4206#9,6:3617\n4206#9,6:3670\n4206#9,6:3723\n4206#9,6:3764\n70#10:3589\n67#10,9:3590\n77#10:3629\n70#10:3695\n67#10,9:3696\n77#10:3735\n70#10:3736\n67#10,9:3737\n77#10:3776\n87#11:3642\n84#11,9:3643\n94#11:3682\n85#12:3780\n59#13:3781\n90#14:3782\n52#15:3784\n52#15:3786\n52#15:3788\n52#15:3790\n52#15:3795\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/AppBarKt\n*L\n968#1:3518\n1301#1:3519\n1301#1:3521\n1301#1:3522\n2457#1:3783\n2458#1:3785\n2461#1:3787\n2462#1:3789\n3510#1:3791\n3511#1:3792\n3512#1:3793\n3516#1:3794\n1301#1:3520\n1340#1:3523,6\n1343#1:3529,6\n1367#1:3535,6\n1859#1:3541,6\n2236#1:3547,6\n3054#1:3556,6\n3010#1:3630,6\n3013#1:3636,6\n3033#1:3683,6\n3036#1:3689,6\n2501#1:3553\n2723#1:3555\n2996#1:3562,6\n2996#1:3577,3\n2996#1:3586,2\n2998#1:3599,6\n2998#1:3614,3\n2998#1:3623,2\n2998#1:3628\n3005#1:3652,6\n3005#1:3667,3\n3005#1:3676,2\n3005#1:3681\n3028#1:3705,6\n3028#1:3720,3\n3028#1:3729,2\n3028#1:3734\n3045#1:3746,6\n3045#1:3761,3\n3045#1:3770,2\n3045#1:3775\n2996#1:3779\n2996#1:3568,9\n2996#1:3588\n2998#1:3605,9\n2998#1:3625,3\n3005#1:3658,9\n3005#1:3678,3\n3028#1:3711,9\n3028#1:3731,3\n3045#1:3752,9\n3045#1:3772,3\n2996#1:3777,2\n2996#1:3580,6\n2998#1:3617,6\n3005#1:3670,6\n3028#1:3723,6\n3045#1:3764,6\n2998#1:3589\n2998#1:3590,9\n2998#1:3629\n3028#1:3695\n3028#1:3696,9\n3028#1:3735\n3045#1:3736\n3045#1:3737,9\n3045#1:3776\n3005#1:3642\n3005#1:3643,9\n3005#1:3682\n1332#1:3780\n2940#1:3781\n2940#1:3782\n2457#1:3784\n2458#1:3786\n2461#1:3788\n2462#1:3790\n3516#1:3795\n*E\n"})
public final class p1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final float f25753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final float f25754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final float f25755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final float f25756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<hy> f25757e = androidx.compose.runtime.y0.l(null, new d1(), 1, null);

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.runtime.g6<ia0> f25758f = androidx.compose.runtime.y0.l(null, new e1(), 1, null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @qd.l
    private static final androidx.compose.animation.core.e0 f25759g = new androidx.compose.animation.core.e0(0.8f, 0.0f, 0.8f, 0.15f);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final float f25760h = 24;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final float f25761i = 28;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final float f25762j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final float f25763k;

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/AppBarKt$BottomAppBar$2\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n+ 6 Box.kt\nandroidx/compose/foundation/layout/BoxKt\n*L\n1#1,3517:1\n99#2,6:3518\n106#2:3554\n79#3,6:3524\n86#3,3:3539\n89#3,2:3548\n93#3:3553\n79#3,6:3564\n86#3,3:3579\n89#3,2:3588\n93#3:3593\n347#4,9:3530\n356#4,3:3550\n347#4,9:3570\n356#4,3:3590\n4206#5,6:3542\n4206#5,6:3582\n70#6:3555\n68#6,8:3556\n77#6:3594\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/AppBarKt$BottomAppBar$2\n*L\n1120#1:3518,6\n1120#1:3554\n1120#1:3524,6\n1120#1:3539,3\n1120#1:3548,2\n1120#1:3553\n1127#1:3564,6\n1127#1:3579,3\n1127#1:3588,2\n1127#1:3593\n1120#1:3530,9\n1120#1:3550,3\n1127#1:3570,9\n1127#1:3590,3\n1120#1:3542,6\n1127#1:3582,6\n1127#1:3555\n1127#1:3556,8\n1127#1:3594\n*E\n"})
    static final class a implements Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f25764a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Function2<androidx.compose.runtime.h0, Integer, Unit> f25765b;

        /* JADX WARN: Multi-variable type inference failed */
        a(Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2) {
            this.f25764a = function3;
            this.f25765b = function2;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, int i10) {
            int i11;
            if ((i10 & 6) == 0) {
                i11 = i10 | (h0Var.M(f9Var) ? 4 : 2);
            } else {
                i11 = i10;
            }
            if (!h0Var.r((i11 & 19) != 18, i11 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1943077286, i11, -1, "androidx.compose.material3.BottomAppBar.<anonymous> (AppBar.kt:1119)");
            }
            g0.a aVar = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.f9.q(f9Var, aVar, 1.0f, false, 2, null);
            t.e eVarW = androidx.compose.foundation.layout.t.f10416a.w();
            e.a aVar2 = androidx.compose.ui.e.f31990a;
            e.c cVarQ = aVar2.q();
            Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25764a;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(eVarW, cVarQ, h0Var, 54);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarQ);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar3.g());
            function3.r(androidx.compose.foundation.layout.h9.f10034a, h0Var, 6);
            h0Var.y();
            if (this.f25765b != null) {
                h0Var.N(1354051795);
                androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(androidx.compose.foundation.layout.u9.d(aVar, 0.0f, 1, null), 0.0f, p1.f25756d, p1.f25755c, 0.0f, 9, null);
                androidx.compose.ui.e eVarC = aVar2.C();
                Function2<androidx.compose.runtime.h0, Integer, Unit> function2 = this.f25765b;
                androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(eVarC, false);
                int iJ2 = androidx.compose.runtime.a0.j(h0Var, 0);
                androidx.compose.runtime.z0 z0VarU2 = h0Var.u();
                androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0Var, g0VarW);
                Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
                if (h0Var.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var.A();
                if (h0Var.Y()) {
                    h0Var.z0(function0B2);
                } else {
                    h0Var.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0Var, f1VarK, h0Var, z0VarU2);
                if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ2))) {
                    androidx.compose.material.o.a(iJ2, h0Var, iJ2, function2A2);
                }
                function2.invoke(h0Var, androidx.compose.material.j.a(aVar3, h0Var, g0VarN2, 0));
                h0Var.y();
                h0Var.J();
            } else {
                h0Var.N(1354317992);
                h0Var.J();
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit r(androidx.compose.foundation.layout.f9 f9Var, androidx.compose.runtime.h0 h0Var, Integer num) {
            d(f9Var, h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nAppBar.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/AppBarKt$BottomAppBarLayout$2\n+ 2 Row.kt\nandroidx/compose/foundation/layout/RowKt\n+ 3 Layout.kt\nandroidx/compose/ui/layout/LayoutKt\n+ 4 Composables.kt\nandroidx/compose/runtime/ComposablesKt\n+ 5 Composer.kt\nandroidx/compose/runtime/Updater\n*L\n1#1,3517:1\n99#2,6:3518\n106#2:3554\n79#3,6:3524\n86#3,3:3539\n89#3,2:3548\n93#3:3553\n347#4,9:3530\n356#4,3:3550\n4206#5,6:3542\n*S KotlinDebug\n*F\n+ 1 AppBar.kt\nandroidx/compose/material3/AppBarKt$BottomAppBarLayout$2\n*L\n1381#1:3518,6\n1381#1:3554\n1381#1:3524,6\n1381#1:3539,3\n1381#1:3548,2\n1381#1:3553\n1381#1:3530,9\n1381#1:3550,3\n1381#1:3542,6\n*E\n"})
    static final class b implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.qa f25766a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ float f25767b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ androidx.compose.foundation.layout.g8 f25768c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ t.e f25769d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> f25770e;

        /* JADX WARN: Multi-variable type inference failed */
        b(androidx.compose.foundation.layout.qa qaVar, float f10, androidx.compose.foundation.layout.g8 g8Var, t.e eVar, Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25766a = qaVar;
            this.f25767b = f10;
            this.f25768c = g8Var;
            this.f25769d = eVar;
            this.f25770e = function3;
        }

        @androidx.compose.runtime.q
        @androidx.compose.runtime.y(applier = "androidx.compose.ui.UiComposable")
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1054101083, i10, -1, "androidx.compose.material3.BottomAppBarLayout.<anonymous> (AppBar.kt:1380)");
            }
            androidx.compose.ui.g0 g0VarQ = androidx.compose.foundation.layout.d8.q(androidx.compose.foundation.layout.u9.i(androidx.compose.foundation.layout.nb.e(androidx.compose.foundation.layout.u9.h(androidx.compose.ui.g0.O, 0.0f, 1, null), this.f25766a), this.f25767b), this.f25768c);
            t.e eVar = this.f25769d;
            e.c cVarQ = androidx.compose.ui.e.f31990a.q();
            Function3<androidx.compose.foundation.layout.f9, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25770e;
            androidx.compose.ui.layout.f1 f1VarE = androidx.compose.foundation.layout.c9.e(eVar, cVarQ, h0Var, 48);
            int iJ = androidx.compose.runtime.a0.j(h0Var, 0);
            androidx.compose.runtime.z0 z0VarU = h0Var.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0Var, g0VarQ);
            g.a aVar = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar.b();
            if (h0Var.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var.A();
            if (h0Var.Y()) {
                h0Var.z0(function0B);
            } else {
                h0Var.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar, h0Var, f1VarE, h0Var, z0VarU);
            if (h0Var.Y() || !Intrinsics.g(h0Var.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0Var, iJ, function2A);
            }
            androidx.compose.runtime.q9.o(h0Var, g0VarN, aVar.g());
            function3.r(androidx.compose.foundation.layout.h9.f10034a, h0Var, 6);
            h0Var.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lkotlinx/coroutines/r0;", "", "velocity", "", "<anonymous>", "(Lkotlinx/coroutines/r0;F)V"}, k = 3, mv = {2, 0, 0})
    @DebugMetadata(c = "androidx.compose.material3.AppBarKt$BottomAppBarLayout$appBarDragModifier$2$1", f = "AppBar.kt", i = {}, l = {1344}, m = "invokeSuspend", n = {}, s = {})
    static final class c extends SuspendLambda implements Function3<kotlinx.coroutines.r0, Float, Continuation<? super Unit>, Object> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        int f25771a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ float f25772b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ r2 f25773c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(r2 r2Var, Continuation<? super c> continuation) {
            super(3, continuation);
            this.f25773c = r2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            int i10 = this.f25771a;
            if (i10 == 0) {
                ResultKt.n(obj);
                float f10 = this.f25772b;
                u2 state = this.f25773c.getState();
                androidx.compose.animation.core.g0<Float> g0VarD = this.f25773c.d();
                androidx.compose.animation.core.n<Float> nVarC = this.f25773c.c();
                this.f25771a = 1;
                if (p1.k1(state, f10, g0VarD, nVarC, this) == coroutineSingletons) {
                    return coroutineSingletons;
                }
            } else {
                if (i10 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.n(obj);
            }
            return Unit.f107790a;
        }

        public final Object j(kotlinx.coroutines.r0 r0Var, float f10, Continuation<? super Unit> continuation) {
            c cVar = new c(this.f25773c, continuation);
            cVar.f25772b = f10;
            return cVar.invokeSuspend(Unit.f107790a);
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Object r(kotlinx.coroutines.r0 r0Var, Float f10, Continuation<? super Unit> continuation) {
            return j(r0Var, f10.floatValue(), continuation);
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class d implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<Boolean, androidx.compose.runtime.h0, Integer, Unit> f25774a;

        /* JADX WARN: Multi-variable type inference failed */
        d(Function3<? super Boolean, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25774a = function3;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1674885936, i10, -1, "androidx.compose.material3.TwoRowsTopAppBar.<anonymous> (AppBar.kt:964)");
            }
            this.f25774a.r(Boolean.TRUE, h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class e implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<Boolean, androidx.compose.runtime.h0, Integer, Unit> f25775a;

        /* JADX WARN: Multi-variable type inference failed */
        e(Function3<? super Boolean, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25775a = function3;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1295408045, i10, -1, "androidx.compose.material3.TwoRowsTopAppBar.<anonymous> (AppBar.kt:968)");
            }
            this.f25775a.r(Boolean.FALSE, h0Var, 6);
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class f implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<Boolean, androidx.compose.runtime.h0, Integer, Unit> f25776a;

        /* JADX WARN: Multi-variable type inference failed */
        f(Function3<? super Boolean, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25776a = function3;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(1843948267, i10, -1, "androidx.compose.material3.TwoRowsTopAppBar.<anonymous> (AppBar.kt:970)");
            }
            Function3<Boolean, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25776a;
            if (function3 == null) {
                h0Var.N(431118634);
            } else {
                h0Var.N(-1787208265);
                function3.r(Boolean.TRUE, h0Var, 6);
            }
            h0Var.J();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    static final class g implements Function2<androidx.compose.runtime.h0, Integer, Unit> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Function3<Boolean, androidx.compose.runtime.h0, Integer, Unit> f25777a;

        /* JADX WARN: Multi-variable type inference failed */
        g(Function3<? super Boolean, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3) {
            this.f25777a = function3;
        }

        @androidx.compose.runtime.q
        public final void d(androidx.compose.runtime.h0 h0Var, int i10) {
            if (!h0Var.r((i10 & 3) != 2, i10 & 1)) {
                h0Var.E();
                return;
            }
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(-1902478807, i10, -1, "androidx.compose.material3.TwoRowsTopAppBar.<anonymous> (AppBar.kt:972)");
            }
            Function3<Boolean, androidx.compose.runtime.h0, Integer, Unit> function3 = this.f25777a;
            if (function3 == null) {
                h0Var.N(-357689013);
            } else {
                h0Var.N(1373934966);
                function3.r(Boolean.FALSE, h0Var, 6);
            }
            h0Var.J();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(androidx.compose.runtime.h0 h0Var, Integer num) {
            d(h0Var, num.intValue());
            return Unit.f107790a;
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.AppBarKt", f = "AppBar.kt", i = {0, 0, 0, 1}, l = {3464, 3480}, m = "settleAppBar", n = {"state", "snapAnimationSpec", "remainingVelocity", "remainingVelocity"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class h extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25778a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25779b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25780c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f25781d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25782e;

        h(Continuation<? super h> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f25781d = obj;
            this.f25782e |= Integer.MIN_VALUE;
            return p1.h1(null, 0.0f, null, null, this);
        }
    }

    /* JADX INFO: compiled from: AppBar.kt */
    @Metadata(k = 3, mv = {2, 0, 0}, xi = 48)
    @DebugMetadata(c = "androidx.compose.material3.AppBarKt", f = "AppBar.kt", i = {0, 0, 0, 1}, l = {2424, 2440}, m = "settleAppBarBottom", n = {"state", "snapAnimationSpec", "remainingVelocity", "remainingVelocity"}, s = {"L$0", "L$1", "L$2", "L$0"})
    static final class i extends ContinuationImpl {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Object f25783a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f25784b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        Object f25785c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        /* synthetic */ Object f25786d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f25787e;

        i(Continuation<? super i> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @qd.m
        public final Object invokeSuspend(@qd.l Object obj) {
            this.f25786d = obj;
            this.f25787e |= Integer.MIN_VALUE;
            return p1.k1(null, 0.0f, null, null, this);
        }
    }

    static {
        float f10 = 16;
        float f11 = 12;
        float f12 = f10 - f11;
        f25753a = f12;
        f25754b = f12;
        f25755c = f10 - f12;
        f25756d = f11 - f12;
        float f13 = 4;
        f25762j = f13;
        f25763k = f10 - f13;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    public static final void A0(final androidx.compose.ui.g0 g0Var, final androidx.compose.material3.internal.o2 o2Var, final long j10, final long j11, final long j12, final long j13, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final androidx.compose.ui.text.v4 v4Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final androidx.compose.ui.text.v4 v4Var2, final Function0<Float> function0, final t.n nVar, e.b bVar, final int i10, final boolean z10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final float f10, androidx.compose.runtime.h0 h0Var, final int i11, final int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        e.b bVar2;
        androidx.compose.runtime.h0 h0Var2;
        int i18;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i19;
        int i20;
        g0.a aVar;
        float f11;
        g.a aVar2;
        androidx.compose.ui.g0 g0VarC;
        boolean z11;
        androidx.compose.ui.g0 g0VarC2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(126395868);
        if ((i11 & 6) == 0) {
            i13 = (h0VarA0.M(g0Var) ? 4 : 2) | i11;
        } else {
            i13 = i11;
        }
        if ((i11 & 48) == 0) {
            i13 |= (i11 & 64) == 0 ? h0VarA0.M(o2Var) : h0VarA0.t0(o2Var) ? 32 : 16;
        }
        if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
            i13 |= h0VarA0.U(j10) ? 256 : 128;
        }
        if ((i11 & 3072) == 0) {
            i14 = i13 | (h0VarA0.U(j11) ? 2048 : 1024);
        } else {
            i14 = i13;
        }
        if ((i11 & 24576) == 0) {
            i14 |= h0VarA0.U(j12) ? 16384 : 8192;
        }
        if ((i11 & n.c.f61245m) == 0) {
            i14 |= h0VarA0.U(j13) ? 131072 : 65536;
        }
        if ((i11 & 1572864) == 0) {
            i14 |= h0VarA0.t0(function2) ? 1048576 : 524288;
        }
        if ((i11 & 12582912) == 0) {
            i15 = 12582912;
            i14 |= h0VarA0.M(v4Var) ? 8388608 : 4194304;
        } else {
            i15 = 12582912;
        }
        if ((i11 & 100663296) == 0) {
            i14 |= h0VarA0.t0(function22) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        }
        if ((i11 & 805306368) == 0) {
            i14 |= h0VarA0.M(v4Var2) ? 536870912 : 268435456;
        }
        if ((i12 & 6) == 0) {
            i16 = i12 | (h0VarA0.t0(function0) ? 4 : 2);
        } else {
            i16 = i12;
        }
        if ((i12 & 48) == 0) {
            i16 |= h0VarA0.M(nVar) ? 32 : 16;
        }
        if ((i12 & androidx.media3.exoplayer.i5.R0) == 0) {
            i16 |= h0VarA0.M(bVar) ? 256 : 128;
        }
        if ((i12 & 3072) == 0) {
            i17 = i10;
            i16 |= h0VarA0.T(i17) ? 2048 : 1024;
        } else {
            i17 = i10;
        }
        if ((i12 & 24576) == 0) {
            i16 |= h0VarA0.P(z10) ? 16384 : 8192;
        }
        if ((i12 & n.c.f61245m) == 0) {
            i16 |= h0VarA0.t0(function23) ? 131072 : 65536;
        }
        if ((i12 & 1572864) == 0) {
            i16 |= h0VarA0.t0(function24) ? 1048576 : 524288;
        }
        if ((i12 & i15) == 0) {
            i16 |= h0VarA0.R(f10) ? 8388608 : 4194304;
        }
        int i21 = i16;
        if (h0VarA0.r(((i14 & 306783379) == 306783378 && (4793491 & i21) == 4793490) ? false : true, i14 & 1)) {
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.Q(126395868, i14, i21, "androidx.compose.material3.TopAppBarLayout (AppBar.kt:2994)");
            }
            int i22 = i21 & 896;
            boolean z12 = ((i14 & org.objectweb.asm.w.Y1) == 32 || ((i14 & 64) != 0 && h0VarA0.M(o2Var))) | ((i21 & org.objectweb.asm.w.Y1) == 32) | (i22 == 256) | ((i21 & 7168) == 2048) | ((29360128 & i21) == 8388608);
            Object objR0 = h0VarA0.r0();
            if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                i18 = i21;
                function25 = function23;
                i19 = i14;
                i20 = i22;
                ca0 ca0Var = new ca0(o2Var, nVar, bVar, i17, f10, null);
                bVar2 = bVar;
                h0VarA0.h0(ca0Var);
                objR0 = ca0Var;
            } else {
                function25 = function23;
                i19 = i14;
                i18 = i21;
                i20 = i22;
                bVar2 = bVar;
            }
            ca0 ca0Var2 = (ca0) objR0;
            int iJ = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN = androidx.compose.ui.n.n(h0VarA0, g0Var);
            g.a aVar3 = androidx.compose.ui.node.g.S;
            Function0<androidx.compose.ui.node.g> function0B = aVar3.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B);
            } else {
                h0VarA0.v();
            }
            androidx.compose.runtime.q9.o(h0VarA0, ca0Var2, aVar3.f());
            androidx.compose.runtime.q9.o(h0VarA0, z0VarU, aVar3.h());
            Function2<androidx.compose.ui.node.g, Integer, Unit> function2C = aVar3.c();
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ))) {
                androidx.compose.material.o.a(iJ, h0VarA0, iJ, function2C);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN, aVar3.g());
            g0.a aVar4 = androidx.compose.ui.g0.O;
            androidx.compose.ui.g0 g0VarB = androidx.compose.ui.layout.n0.b(aVar4, "navigationIcon");
            float f12 = f25762j;
            androidx.compose.ui.g0 g0VarW = androidx.compose.foundation.layout.d8.w(g0VarB, f12, 0.0f, 0.0f, 0.0f, 14, null);
            e.a aVar5 = androidx.compose.ui.e.f31990a;
            androidx.compose.ui.layout.f1 f1VarK = androidx.compose.foundation.layout.c0.k(aVar5.C(), false);
            int iJ2 = androidx.compose.runtime.a0.j(h0VarA0, 0);
            androidx.compose.runtime.z0 z0VarU2 = h0VarA0.u();
            androidx.compose.ui.g0 g0VarN2 = androidx.compose.ui.n.n(h0VarA0, g0VarW);
            Function0<androidx.compose.ui.node.g> function0B2 = aVar3.b();
            if (h0VarA0.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0VarA0.A();
            if (h0VarA0.Y()) {
                h0VarA0.z0(function0B2);
            } else {
                h0VarA0.v();
            }
            Function2 function2A = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarK, h0VarA0, z0VarU2);
            if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ2))) {
                androidx.compose.material.o.a(iJ2, h0VarA0, iJ2, function2A);
            }
            androidx.compose.runtime.q9.o(h0VarA0, g0VarN2, aVar3.g());
            androidx.compose.runtime.h6<androidx.compose.ui.graphics.h2> h6VarE = f7.a().e(androidx.compose.ui.graphics.h2.n(j10));
            int i23 = androidx.compose.runtime.h6.f30453i;
            androidx.compose.runtime.y0.f(h6VarE, function25, h0VarA0, ((i18 >> 12) & org.objectweb.asm.w.Y1) | i23);
            h0VarA0.y();
            if (function22 != null) {
                h0VarA0.N(-1360720648);
                androidx.compose.ui.g0 g0VarU = androidx.compose.foundation.layout.d8.u(androidx.compose.ui.layout.n0.b(aVar4, "title"), f12, 0.0f, 2, null);
                if (z10) {
                    h0VarA0.N(510303260);
                    Object objR02 = h0VarA0.r0();
                    if (objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR02 = new p0();
                        h0VarA0.h0(objR02);
                    }
                    g0VarC2 = androidx.compose.ui.semantics.y.c(aVar4, (Function1) objR02);
                    h0VarA0.J();
                } else {
                    h0VarA0.N(510305197);
                    h0VarA0.J();
                    g0VarC2 = aVar4;
                }
                androidx.compose.ui.g0 g0VarW3 = g0VarU.w3(g0VarC2);
                z11 = (i18 & 14) == 4;
                Object objR03 = h0VarA0.r0();
                if (z11 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR03 = new Function1() { // from class: androidx.compose.material3.a1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return p1.C0(function0, (androidx.compose.ui.graphics.j3) obj);
                        }
                    };
                    h0VarA0.h0(objR03);
                }
                androidx.compose.ui.g0 g0VarC3 = androidx.compose.ui.graphics.i3.c(g0VarW3, (Function1) objR03);
                androidx.compose.ui.layout.f1 f1VarB = androidx.compose.foundation.layout.p0.b(androidx.compose.foundation.layout.t.f10416a.y(), bVar2, h0VarA0, (i20 >> 3) & org.objectweb.asm.w.Y1);
                int iJ3 = androidx.compose.runtime.a0.j(h0VarA0, 0);
                androidx.compose.runtime.z0 z0VarU3 = h0VarA0.u();
                androidx.compose.ui.g0 g0VarN3 = androidx.compose.ui.n.n(h0VarA0, g0VarC3);
                Function0<androidx.compose.ui.node.g> function0B3 = aVar3.b();
                if (h0VarA0.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0VarA0.A();
                if (h0VarA0.Y()) {
                    h0VarA0.z0(function0B3);
                } else {
                    h0VarA0.v();
                }
                Function2 function2A2 = androidx.compose.material.n.a(aVar3, h0VarA0, f1VarB, h0VarA0, z0VarU3);
                if (h0VarA0.Y() || !Intrinsics.g(h0VarA0.r0(), Integer.valueOf(iJ3))) {
                    androidx.compose.material.o.a(iJ3, h0VarA0, iJ3, function2A2);
                }
                androidx.compose.runtime.q9.o(h0VarA0, g0VarN3, aVar3.g());
                int i24 = i19 >> 18;
                int i25 = i19 >> 12;
                androidx.compose.material3.internal.k3.b(j11, v4Var, function2, h0VarA0, ((i19 >> 9) & 14) | (i24 & org.objectweb.asm.w.Y1) | (i25 & 896));
                int i26 = (i25 & 14) | ((i19 >> 24) & org.objectweb.asm.w.Y1) | (i24 & 896);
                aVar = aVar4;
                aVar2 = aVar3;
                h0Var2 = h0VarA0;
                f11 = f12;
                androidx.compose.material3.internal.k3.b(j12, v4Var2, function22, h0Var2, i26);
                h0Var2.y();
                h0Var2.J();
            } else {
                aVar = aVar4;
                f11 = f12;
                aVar2 = aVar3;
                h0Var2 = h0VarA0;
                h0Var2.N(-1359701523);
                androidx.compose.ui.g0 g0VarU2 = androidx.compose.foundation.layout.d8.u(androidx.compose.ui.layout.n0.b(aVar, "title"), f11, 0.0f, 2, null);
                if (z10) {
                    h0Var2.N(510338172);
                    Object objR04 = h0Var2.r0();
                    if (objR04 == androidx.compose.runtime.h0.f30440a.a()) {
                        objR04 = new i1();
                        h0Var2.h0(objR04);
                    }
                    g0VarC = androidx.compose.ui.semantics.y.c(aVar, (Function1) objR04);
                    h0Var2.J();
                } else {
                    h0Var2.N(510340109);
                    h0Var2.J();
                    g0VarC = aVar;
                }
                androidx.compose.ui.g0 g0VarW32 = g0VarU2.w3(g0VarC);
                z11 = (i18 & 14) == 4;
                Object objR05 = h0Var2.r0();
                if (z11 || objR05 == androidx.compose.runtime.h0.f30440a.a()) {
                    objR05 = new Function1() { // from class: androidx.compose.material3.j1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return p1.E0(function0, (androidx.compose.ui.graphics.j3) obj);
                        }
                    };
                    h0Var2.h0(objR05);
                }
                androidx.compose.ui.g0 g0VarC4 = androidx.compose.ui.graphics.i3.c(g0VarW32, (Function1) objR05);
                androidx.compose.ui.layout.f1 f1VarK2 = androidx.compose.foundation.layout.c0.k(aVar5.C(), false);
                int iJ4 = androidx.compose.runtime.a0.j(h0Var2, 0);
                androidx.compose.runtime.z0 z0VarU4 = h0Var2.u();
                androidx.compose.ui.g0 g0VarN4 = androidx.compose.ui.n.n(h0Var2, g0VarC4);
                Function0<androidx.compose.ui.node.g> function0B4 = aVar2.b();
                if (h0Var2.b0() == null) {
                    androidx.compose.runtime.a0.r();
                    throw null;
                }
                h0Var2.A();
                if (h0Var2.Y()) {
                    h0Var2.z0(function0B4);
                } else {
                    h0Var2.v();
                }
                Function2 function2A3 = androidx.compose.material.n.a(aVar2, h0Var2, f1VarK2, h0Var2, z0VarU4);
                if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ4))) {
                    androidx.compose.material.o.a(iJ4, h0Var2, iJ4, function2A3);
                }
                androidx.compose.runtime.q9.o(h0Var2, g0VarN4, aVar2.g());
                androidx.compose.material3.internal.k3.b(j11, v4Var, function2, h0Var2, ((i19 >> 9) & 14) | ((i19 >> 18) & org.objectweb.asm.w.Y1) | ((i19 >> 12) & 896));
                h0Var2.y();
                h0Var2.J();
            }
            androidx.compose.ui.g0 g0VarW2 = androidx.compose.foundation.layout.d8.w(androidx.compose.ui.layout.n0.b(aVar, "actionIcons"), 0.0f, 0.0f, f11, 0.0f, 11, null);
            androidx.compose.ui.layout.f1 f1VarK3 = androidx.compose.foundation.layout.c0.k(aVar5.C(), false);
            int iJ5 = androidx.compose.runtime.a0.j(h0Var2, 0);
            androidx.compose.runtime.z0 z0VarU5 = h0Var2.u();
            androidx.compose.ui.g0 g0VarN5 = androidx.compose.ui.n.n(h0Var2, g0VarW2);
            Function0<androidx.compose.ui.node.g> function0B5 = aVar2.b();
            if (h0Var2.b0() == null) {
                androidx.compose.runtime.a0.r();
                throw null;
            }
            h0Var2.A();
            if (h0Var2.Y()) {
                h0Var2.z0(function0B5);
            } else {
                h0Var2.v();
            }
            Function2 function2A4 = androidx.compose.material.n.a(aVar2, h0Var2, f1VarK3, h0Var2, z0VarU5);
            if (h0Var2.Y() || !Intrinsics.g(h0Var2.r0(), Integer.valueOf(iJ5))) {
                androidx.compose.material.o.a(iJ5, h0Var2, iJ5, function2A4);
            }
            androidx.compose.runtime.q9.o(h0Var2, g0VarN5, aVar2.g());
            androidx.compose.runtime.y0.f(f7.a().e(androidx.compose.ui.graphics.h2.n(j13)), function24, h0Var2, ((i18 >> 15) & org.objectweb.asm.w.Y1) | i23);
            h0Var2.y();
            h0Var2.y();
            if (androidx.compose.runtime.j0.G()) {
                androidx.compose.runtime.j0.P();
            }
        } else {
            bVar2 = bVar;
            h0Var2 = h0VarA0;
            h0Var2.E();
        }
        androidx.compose.runtime.o7 o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
            final e.b bVar3 = bVar2;
            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return p1.F0(g0Var, o2Var, j10, j11, j12, j13, function2, v4Var, function22, v4Var2, function0, nVar, bVar3, i10, z10, function23, function24, f10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Unit B0(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit C0(Function0 function0, androidx.compose.ui.graphics.j3 j3Var) {
        j3Var.setAlpha(((Number) function0.invoke()).floatValue());
        return Unit.f107790a;
    }

    private static final Unit D0(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    public static Unit E(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit E0(Function0 function0, androidx.compose.ui.graphics.j3 j3Var) {
        j3Var.setAlpha(((Number) function0.invoke()).floatValue());
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit F0(androidx.compose.ui.g0 g0Var, androidx.compose.material3.internal.o2 o2Var, long j10, long j11, long j12, long j13, Function2 function2, androidx.compose.ui.text.v4 v4Var, Function2 function22, androidx.compose.ui.text.v4 v4Var2, Function0 function0, t.n nVar, e.b bVar, int i10, boolean z10, Function2 function23, Function2 function24, float f10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        A0(g0Var, o2Var, j10, j11, j12, j13, function2, v4Var, function22, v4Var2, function0, nVar, bVar, i10, z10, function23, function24, f10, h0Var, androidx.compose.runtime.n6.a(i11 | 1), androidx.compose.runtime.n6.a(i12));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit G0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, float f10, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        y0(function2, g0Var, function22, function3, f10, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit H0(Function2 function2, Function2 function22, androidx.compose.ui.g0 g0Var, Function2 function23, Function3 function3, e.b bVar, float f10, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        z0(function2, function22, g0Var, function23, function3, bVar, f10, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0111  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x012d  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0109  */
    @androidx.compose.runtime.r(scheme = "[0[0][0][_][_]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void I0(@qd.l final Function3<? super Boolean, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function3<? super Boolean, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33, @qd.m e.b bVar, float f10, float f11, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m v90 v90Var, @qd.m da0 da0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function3<? super Boolean, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        int i16;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function35;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        androidx.compose.runtime.h0 h0Var2;
        final e.b bVar2;
        final float f12;
        final v90 v90Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function3<? super Boolean, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function36;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function37;
        final float f13;
        final androidx.compose.foundation.layout.qa qaVar2;
        final da0 da0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        float f14;
        float f15;
        androidx.compose.foundation.layout.qa qaVarW;
        int i24;
        v90 v90VarD;
        da0 da0Var3;
        v90 v90Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function38;
        e.b bVar3;
        androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.ui.g0 g0Var4;
        int i25;
        float fT;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1672878784);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i26 = i12 & 2;
        if (i26 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function34 = function32;
                    i13 |= h0VarA0.t0(function34) ? 256 : 128;
                }
                i15 = i12 & 8;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function22 = function2;
                        i13 |= h0VarA0.t0(function22) ? 2048 : 1024;
                    }
                    i16 = i12 & 16;
                    if (i16 != 0) {
                        if ((i10 & 24576) == 0) {
                            function35 = function33;
                            i13 |= h0VarA0.t0(function35) ? 16384 : 8192;
                        }
                        i17 = i12 & 32;
                        if (i17 != 0) {
                            i13 |= n.c.f61245m;
                        } else if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.M(bVar) ? 131072 : 65536;
                        }
                        i18 = i12 & 64;
                        if (i18 != 0) {
                            i13 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.R(f10) ? 1048576 : 524288;
                        }
                        i19 = i12 & 128;
                        if (i19 != 0) {
                            i13 |= 12582912;
                        } else if ((i10 & 12582912) == 0) {
                            i13 |= h0VarA0.R(f11) ? 8388608 : 4194304;
                        }
                        if ((i10 & 100663296) == 0) {
                            i13 |= ((i12 & 256) == 0 && h0VarA0.M(qaVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i10 & 805306368) == 0) {
                            i13 |= ((i12 & 512) == 0 && h0VarA0.M(v90Var)) ? 536870912 : 268435456;
                        }
                        i20 = i12 & 1024;
                        if (i20 != 0) {
                            i21 = i20;
                            i22 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            i21 = i20;
                            i22 = i11 | (h0VarA0.M(da0Var) ? 4 : 2);
                        } else {
                            i21 = i20;
                            i22 = i11;
                        }
                        i23 = i13;
                        if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i26 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i14 != 0) {
                                    function34 = null;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2X = i15 != 0 ? s6.f27009a.x() : function22;
                                Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3M = i16 != 0 ? s6.f27009a.m() : function35;
                                e.b bVarU = i17 != 0 ? androidx.compose.ui.e.f31990a.u() : bVar;
                                if (i18 != 0) {
                                    androidx.compose.ui.unit.i.f37235b.getClass();
                                    f14 = androidx.compose.ui.unit.i.f37238e;
                                } else {
                                    f14 = f10;
                                }
                                if (i19 != 0) {
                                    androidx.compose.ui.unit.i.f37235b.getClass();
                                    f15 = androidx.compose.ui.unit.i.f37238e;
                                } else {
                                    f15 = f11;
                                }
                                if ((i12 & 256) != 0) {
                                    qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                    i24 = i23 & (-234881025);
                                } else {
                                    qaVarW = qaVar;
                                    i24 = i23;
                                }
                                if ((i12 & 512) != 0) {
                                    v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                    i24 &= -1879048193;
                                } else {
                                    v90VarD = v90Var;
                                }
                                if (i21 != 0) {
                                    v90Var3 = v90VarD;
                                    function24 = function2X;
                                    function38 = function3M;
                                    bVar3 = bVarU;
                                    qaVar3 = qaVarW;
                                    da0Var3 = null;
                                } else {
                                    da0Var3 = da0Var;
                                    v90Var3 = v90VarD;
                                    function24 = function2X;
                                    function38 = function3M;
                                    bVar3 = bVarU;
                                    qaVar3 = qaVarW;
                                }
                                g0Var4 = g0Var5;
                                i25 = i24;
                            } else {
                                h0VarA0.E();
                                i25 = (i12 & 256) != 0 ? i23 & (-234881025) : i23;
                                if ((i12 & 512) != 0) {
                                    i25 &= -1879048193;
                                }
                                bVar3 = bVar;
                                f15 = f11;
                                qaVar3 = qaVar;
                                v90Var3 = v90Var;
                                da0Var3 = da0Var;
                                function24 = function22;
                                function38 = function35;
                                f14 = f10;
                                g0Var4 = g0Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1672878784, i25, i22, "androidx.compose.material3.TwoRowsTopAppBar (AppBar.kt:962)");
                            }
                            c0.c cVar = c0.c.f66789a;
                            androidx.compose.ui.text.v4 v4VarE = ma0.e(cVar.d(), h0VarA0, 6);
                            c0.e eVar = c0.e.f67012a;
                            androidx.compose.ui.text.v4 v4VarE2 = ma0.e(eVar.c(), h0VarA0, 6);
                            float f16 = 0;
                            androidx.compose.ui.text.v4 v4VarE3 = ma0.e(cVar.c(), h0VarA0, 6);
                            androidx.compose.ui.text.v4 v4VarE4 = ma0.e(eVar.b(), h0VarA0, 6);
                            androidx.compose.ui.unit.i.f37235b.getClass();
                            float fR = (androidx.compose.ui.unit.i.l(f14, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(f14, androidx.compose.ui.unit.i.f37237d)) ? aa0.f20216a.r() : f14;
                            if (androidx.compose.ui.unit.i.l(f15, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(f15, androidx.compose.ui.unit.i.f37237d)) {
                                fT = function34 != null ? aa0.f20216a.t() : aa0.f20216a.u();
                            } else {
                                fT = f15;
                            }
                            androidx.compose.runtime.internal.g gVarE = androidx.compose.runtime.internal.a0.e(-1674885936, true, new d(function3), h0VarA0, 54);
                            androidx.compose.runtime.internal.g gVarE2 = androidx.compose.runtime.internal.a0.e(1295408045, true, new e(function3), h0VarA0, 54);
                            androidx.compose.runtime.internal.g gVarE3 = androidx.compose.runtime.internal.a0.e(1843948267, true, new f(function34), h0VarA0, 54);
                            androidx.compose.runtime.internal.g gVarE4 = androidx.compose.runtime.internal.a0.e(-1902478807, true, new g(function34), h0VarA0, 54);
                            int i27 = ((i25 >> 3) & 14) | 102263856;
                            int i28 = i25 >> 6;
                            int i29 = ((i25 >> 15) & 14) | (i28 & org.objectweb.asm.w.Y1) | (i28 & 896);
                            int i30 = i25 >> 9;
                            h0Var2 = h0VarA0;
                            J0(g0Var4, gVarE, v4VarE, f16, gVarE2, v4VarE2, gVarE3, v4VarE3, gVarE4, v4VarE4, bVar3, function24, function38, fR, fT, qaVar3, v90Var3, da0Var3, h0Var2, i27, (i30 & 3670016) | i29 | (458752 & i30) | ((i22 << 21) & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            function36 = function34;
                            f13 = f14;
                            f12 = f15;
                            g0Var3 = g0Var4;
                            bVar2 = bVar3;
                            function23 = function24;
                            function37 = function38;
                            qaVar2 = qaVar3;
                            v90Var2 = v90Var3;
                            da0Var2 = da0Var3;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            bVar2 = bVar;
                            f12 = f11;
                            v90Var2 = v90Var;
                            g0Var3 = g0Var2;
                            function36 = function34;
                            function23 = function22;
                            function37 = function35;
                            f13 = f10;
                            qaVar2 = qaVar;
                            da0Var2 = da0Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.f0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p1.K0(function3, g0Var3, function36, function23, function37, bVar2, f13, f12, qaVar2, v90Var2, da0Var2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 24576;
                    function35 = function33;
                    i17 = i12 & 32;
                    if (i17 != 0) {
                    }
                    i18 = i12 & 64;
                    if (i18 != 0) {
                    }
                    i19 = i12 & 128;
                    if (i19 != 0) {
                    }
                    if ((i10 & 100663296) == 0) {
                    }
                    if ((i10 & 805306368) == 0) {
                    }
                    i20 = i12 & 1024;
                    if (i20 != 0) {
                    }
                    i23 = i13;
                    if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function22 = function2;
                i16 = i12 & 16;
                if (i16 != 0) {
                }
                function35 = function33;
                i17 = i12 & 32;
                if (i17 != 0) {
                }
                i18 = i12 & 64;
                if (i18 != 0) {
                }
                i19 = i12 & 128;
                if (i19 != 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                i20 = i12 & 1024;
                if (i20 != 0) {
                }
                i23 = i13;
                if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function34 = function32;
            i15 = i12 & 8;
            if (i15 != 0) {
            }
            function22 = function2;
            i16 = i12 & 16;
            if (i16 != 0) {
            }
            function35 = function33;
            i17 = i12 & 32;
            if (i17 != 0) {
            }
            i18 = i12 & 64;
            if (i18 != 0) {
            }
            i19 = i12 & 128;
            if (i19 != 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            i20 = i12 & 1024;
            if (i20 != 0) {
            }
            i23 = i13;
            if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        function34 = function32;
        i15 = i12 & 8;
        if (i15 != 0) {
        }
        function22 = function2;
        i16 = i12 & 16;
        if (i16 != 0) {
        }
        function35 = function33;
        i17 = i12 & 32;
        if (i17 != 0) {
        }
        i18 = i12 & 64;
        if (i18 != 0) {
        }
        i19 = i12 & 128;
        if (i19 != 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i20 = i12 & 1024;
        if (i20 != 0) {
        }
        i23 = i13;
        if (h0VarA0.r(((i23 & 306783379) == 306783378 && (i22 & 3) == 2) ? false : true, i23 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x016d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0192  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x01e7  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:187:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:189:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x023c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:214:0x02a4  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x02ae  */
    /* JADX WARN: Removed duplicated region for block: B:219:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0110  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0115  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void J0(androidx.compose.ui.g0 g0Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final androidx.compose.ui.text.v4 v4Var, final float f10, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final androidx.compose.ui.text.v4 v4Var2, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final androidx.compose.ui.text.v4 v4Var3, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24, final androidx.compose.ui.text.v4 v4Var4, final e.b bVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25, final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, final float f11, final float f12, final androidx.compose.foundation.layout.qa qaVar, final v90 v90Var, final da0 da0Var, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        androidx.compose.ui.text.v4 v4Var5;
        float f13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        androidx.compose.ui.text.v4 v4Var6;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        int i14;
        float f14;
        int i15;
        int i16;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1092180406);
        int i17 = i12 & 1;
        if (i17 != 0) {
            i13 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i13 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
            function26 = function2;
        } else {
            function26 = function2;
            if ((i10 & 48) == 0) {
                i13 |= h0VarA0.t0(function26) ? 32 : 16;
            }
        }
        if ((i12 & 4) != 0) {
            i13 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                v4Var5 = v4Var;
                i13 |= h0VarA0.M(v4Var5) ? 256 : 128;
            }
            if ((i12 & 8) == 0) {
                i13 |= 3072;
            } else {
                if ((i10 & 3072) == 0) {
                    f13 = f10;
                    i13 |= h0VarA0.R(f13) ? 2048 : 1024;
                }
                if ((i12 & 16) != 0) {
                    i13 |= 24576;
                } else {
                    if ((i10 & 24576) == 0) {
                        function27 = function22;
                        i13 |= h0VarA0.t0(function27) ? 16384 : 8192;
                    }
                    if ((i12 & 32) == 0) {
                        i13 |= n.c.f61245m;
                        v4Var6 = v4Var2;
                    } else {
                        v4Var6 = v4Var2;
                        if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.M(v4Var6) ? 131072 : 65536;
                        }
                    }
                    if ((i12 & 64) == 0) {
                        i13 |= 1572864;
                        function28 = function23;
                    } else {
                        function28 = function23;
                        if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.t0(function28) ? 1048576 : 524288;
                        }
                    }
                    if ((i12 & 128) == 0) {
                        i13 |= 12582912;
                    } else {
                        if ((i10 & 12582912) == 0) {
                            i13 |= h0VarA0.M(v4Var3) ? 8388608 : 4194304;
                        }
                        if ((i12 & 256) != 0) {
                            i13 |= 100663296;
                        } else {
                            if ((i10 & 100663296) == 0) {
                                i13 |= h0VarA0.t0(function24) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            if ((i12 & 512) == 0) {
                                i13 |= 805306368;
                            } else {
                                if ((i10 & 805306368) == 0) {
                                    i13 |= h0VarA0.M(v4Var4) ? 536870912 : 268435456;
                                }
                                if ((i12 & 1024) != 0) {
                                    i14 = i11 | 6;
                                } else if ((i11 & 6) == 0) {
                                    i14 = i11 | (h0VarA0.M(bVar) ? 4 : 2);
                                } else {
                                    i14 = i11;
                                }
                                if ((i12 & 2048) != 0) {
                                    i14 |= 48;
                                } else if ((i11 & 48) == 0) {
                                    i14 |= h0VarA0.t0(function25) ? 32 : 16;
                                }
                                int i18 = i14;
                                if ((i12 & 4096) != 0) {
                                    i18 |= androidx.media3.exoplayer.i5.R0;
                                } else {
                                    if ((i11 & androidx.media3.exoplayer.i5.R0) == 0) {
                                        i18 |= h0VarA0.t0(function3) ? 256 : 128;
                                    }
                                    if ((i12 & 8192) == 0) {
                                        i18 |= 3072;
                                    } else {
                                        if ((i11 & 3072) == 0) {
                                            i18 |= h0VarA0.R(f11) ? 2048 : 1024;
                                        }
                                        if ((i12 & 16384) == 0) {
                                            if ((i11 & 24576) == 0) {
                                                f14 = f12;
                                                i18 |= h0VarA0.R(f14) ? 16384 : 8192;
                                            }
                                            if ((i12 & 32768) == 0) {
                                                i15 = i18 | n.c.f61245m;
                                            } else {
                                                int i19 = i18;
                                                if ((i11 & n.c.f61245m) == 0) {
                                                    i15 = i19 | (h0VarA0.M(qaVar) ? 131072 : 65536);
                                                } else {
                                                    i15 = i19;
                                                }
                                            }
                                            if ((i12 & 65536) == 0) {
                                                i15 |= 1572864;
                                            } else if ((i11 & 1572864) == 0) {
                                                i15 |= h0VarA0.M(v90Var) ? 1048576 : 524288;
                                            }
                                            if ((i12 & 131072) == 0) {
                                                i15 |= 12582912;
                                            } else if ((i11 & 12582912) == 0) {
                                                i15 |= h0VarA0.M(da0Var) ? 8388608 : 4194304;
                                            }
                                            i16 = i15;
                                            if (h0VarA0.r((i13 & 306783379) == 306783378 || (4793491 & i16) != 4793490, i13 & 1)) {
                                                h0VarA0.E();
                                                g0Var3 = g0Var2;
                                            } else {
                                                androidx.compose.ui.g0 g0Var4 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                                if (androidx.compose.runtime.j0.G()) {
                                                    androidx.compose.runtime.j0.Q(1092180406, i13, i16, "androidx.compose.material3.TwoRowsTopAppBar (AppBar.kt:2700)");
                                                }
                                                ((ia0) h0VarA0.f0(f25758f)).a(new ja0(g0Var4, function26, v4Var5, f13, function27, v4Var6, function28, v4Var3, function24, v4Var4, bVar, function25, function3, f11, f14, qaVar, v90Var, da0Var, null), h0VarA0, 0);
                                                if (androidx.compose.runtime.j0.G()) {
                                                    androidx.compose.runtime.j0.P();
                                                }
                                                g0Var3 = g0Var4;
                                            }
                                            o7VarC0 = h0VarA0.c0();
                                            if (o7VarC0 == null) {
                                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.h1
                                                    @Override // kotlin.jvm.functions.Function2
                                                    public final Object invoke(Object obj, Object obj2) {
                                                        return p1.L0(g0Var3, function2, v4Var, f10, function22, v4Var2, function23, v4Var3, function24, v4Var4, bVar, function25, function3, f11, f12, qaVar, v90Var, da0Var, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                                    }
                                                });
                                                return;
                                            }
                                            return;
                                        }
                                        i18 |= 24576;
                                        f14 = f12;
                                        if ((i12 & 32768) == 0) {
                                        }
                                        if ((i12 & 65536) == 0) {
                                        }
                                        if ((i12 & 131072) == 0) {
                                        }
                                        i16 = i15;
                                        if (h0VarA0.r((i13 & 306783379) == 306783378 || (4793491 & i16) != 4793490, i13 & 1)) {
                                        }
                                        o7VarC0 = h0VarA0.c0();
                                        if (o7VarC0 == null) {
                                        }
                                    }
                                    if ((i12 & 16384) == 0) {
                                    }
                                    f14 = f12;
                                    if ((i12 & 32768) == 0) {
                                    }
                                    if ((i12 & 65536) == 0) {
                                    }
                                    if ((i12 & 131072) == 0) {
                                    }
                                    i16 = i15;
                                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (4793491 & i16) != 4793490, i13 & 1)) {
                                    }
                                    o7VarC0 = h0VarA0.c0();
                                    if (o7VarC0 == null) {
                                    }
                                }
                                if ((i12 & 8192) == 0) {
                                }
                                if ((i12 & 16384) == 0) {
                                }
                                f14 = f12;
                                if ((i12 & 32768) == 0) {
                                }
                                if ((i12 & 65536) == 0) {
                                }
                                if ((i12 & 131072) == 0) {
                                }
                                i16 = i15;
                                if (h0VarA0.r((i13 & 306783379) == 306783378 || (4793491 & i16) != 4793490, i13 & 1)) {
                                }
                                o7VarC0 = h0VarA0.c0();
                                if (o7VarC0 == null) {
                                }
                            }
                            if ((i12 & 1024) != 0) {
                            }
                            if ((i12 & 2048) != 0) {
                            }
                            int i182 = i14;
                            if ((i12 & 4096) != 0) {
                            }
                            if ((i12 & 8192) == 0) {
                            }
                            if ((i12 & 16384) == 0) {
                            }
                            f14 = f12;
                            if ((i12 & 32768) == 0) {
                            }
                            if ((i12 & 65536) == 0) {
                            }
                            if ((i12 & 131072) == 0) {
                            }
                            i16 = i15;
                            if (h0VarA0.r((i13 & 306783379) == 306783378 || (4793491 & i16) != 4793490, i13 & 1)) {
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 == null) {
                            }
                        }
                        if ((i12 & 512) == 0) {
                        }
                        if ((i12 & 1024) != 0) {
                        }
                        if ((i12 & 2048) != 0) {
                        }
                        int i1822 = i14;
                        if ((i12 & 4096) != 0) {
                        }
                        if ((i12 & 8192) == 0) {
                        }
                        if ((i12 & 16384) == 0) {
                        }
                        f14 = f12;
                        if ((i12 & 32768) == 0) {
                        }
                        if ((i12 & 65536) == 0) {
                        }
                        if ((i12 & 131072) == 0) {
                        }
                        i16 = i15;
                        if (h0VarA0.r((i13 & 306783379) == 306783378 || (4793491 & i16) != 4793490, i13 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    if ((i12 & 256) != 0) {
                    }
                    if ((i12 & 512) == 0) {
                    }
                    if ((i12 & 1024) != 0) {
                    }
                    if ((i12 & 2048) != 0) {
                    }
                    int i18222 = i14;
                    if ((i12 & 4096) != 0) {
                    }
                    if ((i12 & 8192) == 0) {
                    }
                    if ((i12 & 16384) == 0) {
                    }
                    f14 = f12;
                    if ((i12 & 32768) == 0) {
                    }
                    if ((i12 & 65536) == 0) {
                    }
                    if ((i12 & 131072) == 0) {
                    }
                    i16 = i15;
                    if (h0VarA0.r((i13 & 306783379) == 306783378 || (4793491 & i16) != 4793490, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function27 = function22;
                if ((i12 & 32) == 0) {
                }
                if ((i12 & 64) == 0) {
                }
                if ((i12 & 128) == 0) {
                }
                if ((i12 & 256) != 0) {
                }
                if ((i12 & 512) == 0) {
                }
                if ((i12 & 1024) != 0) {
                }
                if ((i12 & 2048) != 0) {
                }
                int i182222 = i14;
                if ((i12 & 4096) != 0) {
                }
                if ((i12 & 8192) == 0) {
                }
                if ((i12 & 16384) == 0) {
                }
                f14 = f12;
                if ((i12 & 32768) == 0) {
                }
                if ((i12 & 65536) == 0) {
                }
                if ((i12 & 131072) == 0) {
                }
                i16 = i15;
                if (h0VarA0.r((i13 & 306783379) == 306783378 || (4793491 & i16) != 4793490, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 == null) {
                }
            }
            f13 = f10;
            if ((i12 & 16) != 0) {
            }
            function27 = function22;
            if ((i12 & 32) == 0) {
            }
            if ((i12 & 64) == 0) {
            }
            if ((i12 & 128) == 0) {
            }
            if ((i12 & 256) != 0) {
            }
            if ((i12 & 512) == 0) {
            }
            if ((i12 & 1024) != 0) {
            }
            if ((i12 & 2048) != 0) {
            }
            int i1822222 = i14;
            if ((i12 & 4096) != 0) {
            }
            if ((i12 & 8192) == 0) {
            }
            if ((i12 & 16384) == 0) {
            }
            f14 = f12;
            if ((i12 & 32768) == 0) {
            }
            if ((i12 & 65536) == 0) {
            }
            if ((i12 & 131072) == 0) {
            }
            i16 = i15;
            if (h0VarA0.r((i13 & 306783379) == 306783378 || (4793491 & i16) != 4793490, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 == null) {
            }
        }
        v4Var5 = v4Var;
        if ((i12 & 8) == 0) {
        }
        f13 = f10;
        if ((i12 & 16) != 0) {
        }
        function27 = function22;
        if ((i12 & 32) == 0) {
        }
        if ((i12 & 64) == 0) {
        }
        if ((i12 & 128) == 0) {
        }
        if ((i12 & 256) != 0) {
        }
        if ((i12 & 512) == 0) {
        }
        if ((i12 & 1024) != 0) {
        }
        if ((i12 & 2048) != 0) {
        }
        int i18222222 = i14;
        if ((i12 & 4096) != 0) {
        }
        if ((i12 & 8192) == 0) {
        }
        if ((i12 & 16384) == 0) {
        }
        f14 = f12;
        if ((i12 & 32768) == 0) {
        }
        if ((i12 & 65536) == 0) {
        }
        if ((i12 & 131072) == 0) {
        }
        i16 = i15;
        if (h0VarA0.r((i13 & 306783379) == 306783378 || (4793491 & i16) != 4793490, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit K0(Function3 function3, androidx.compose.ui.g0 g0Var, Function3 function32, Function2 function2, Function3 function33, e.b bVar, float f10, float f11, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        I0(function3, g0Var, function32, function2, function33, bVar, f10, f11, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:125:0x01be  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:130:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00e6  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void L(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jE;
        long jG;
        float f11;
        int i13;
        androidx.compose.foundation.layout.g8 g8VarG;
        androidx.compose.foundation.layout.qa qaVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final float f12;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.layout.g8 g8Var3;
        androidx.compose.foundation.layout.qa qaVarL;
        int i14;
        long j14;
        long j15;
        float f13;
        androidx.compose.ui.g0 g0Var4;
        int i15;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(107726720);
        int i16 = i11 & 1;
        if (i16 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                jE = j10;
                int i17 = h0VarA0.U(jE) ? 32 : 16;
                i12 |= i17;
            } else {
                jE = j10;
            }
            i12 |= i17;
        } else {
            jE = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                jG = j11;
                int i18 = h0VarA0.U(jG) ? 256 : 128;
                i12 |= i18;
            } else {
                jG = j11;
            }
            i12 |= i18;
        } else {
            jG = j11;
        }
        int i19 = i11 & 8;
        if (i19 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                f11 = f10;
                i12 |= h0VarA0.R(f11) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    g8VarG = g8Var;
                    i12 |= h0VarA0.M(g8VarG) ? 16384 : 8192;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        qaVar2 = qaVar;
                        int i20 = h0VarA0.M(qaVar2) ? 131072 : 65536;
                        i12 |= i20;
                    } else {
                        qaVar2 = qaVar;
                    }
                    i12 |= i20;
                } else {
                    qaVar2 = qaVar;
                }
                if ((i11 & 64) == 0) {
                    if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 1048576 : 524288;
                    }
                    if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        j12 = jE;
                        j13 = jG;
                        f12 = f11;
                        g8Var2 = g8VarG;
                        qaVar3 = qaVar2;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            androidx.compose.ui.g0 g0Var5 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                            if ((i11 & 2) != 0) {
                                jE = q2.f26280a.e(h0VarA0, 6);
                                i12 &= -113;
                            }
                            if ((i11 & 4) != 0) {
                                jG = r6.g(jE, h0VarA0, (i12 >> 3) & 14);
                                i12 &= -897;
                            }
                            if (i19 != 0) {
                                f11 = q2.f26280a.f();
                            }
                            if (i13 != 0) {
                                g8VarG = q2.f26280a.g();
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                                qaVarL = q2.f26280a.l(h0VarA0, 6);
                                j15 = jG;
                                g8Var3 = g8VarG;
                                i14 = 1572864;
                                j14 = jE;
                            } else {
                                g8Var3 = g8VarG;
                                qaVarL = qaVar2;
                                i14 = 1572864;
                                j14 = jE;
                                j15 = jG;
                            }
                            f13 = f11;
                            g0Var4 = g0Var5;
                            i15 = 107726720;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 2) != 0) {
                                i12 &= -113;
                            }
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                            g8Var3 = g8VarG;
                            qaVarL = qaVar2;
                            i14 = 1572864;
                            i15 = 107726720;
                            j14 = jE;
                            j15 = jG;
                            f13 = f11;
                            g0Var4 = g0Var2;
                        }
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.Q(i15, i12, -1, "androidx.compose.material3.BottomAppBar (AppBar.kt:1173)");
                        }
                        h0Var2 = h0VarA0;
                        N(g0Var4, j14, j15, f13, g8Var3, qaVarL, null, function3, h0Var2, (i12 & 14) | i14 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (29360128 & (i12 << 3)), 0);
                        if (androidx.compose.runtime.j0.G()) {
                            androidx.compose.runtime.j0.P();
                        }
                        g0Var3 = g0Var4;
                        j12 = j14;
                        j13 = j15;
                        f12 = f13;
                        g8Var2 = g8Var3;
                        qaVar3 = qaVarL;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.v0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return p1.W(g0Var3, j12, j13, f12, g8Var2, qaVar3, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 1572864;
                if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g8VarG = g8Var;
            if ((196608 & i10) == 0) {
            }
            if ((i11 & 64) == 0) {
            }
            if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        f11 = f10;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        g8VarG = g8Var;
        if ((196608 & i10) == 0) {
        }
        if ((i11 & 64) == 0) {
        }
        if (h0VarA0.r((i12 & 599187) == 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit L0(androidx.compose.ui.g0 g0Var, Function2 function2, androidx.compose.ui.text.v4 v4Var, float f10, Function2 function22, androidx.compose.ui.text.v4 v4Var2, Function2 function23, androidx.compose.ui.text.v4 v4Var3, Function2 function24, androidx.compose.ui.text.v4 v4Var4, e.b bVar, Function2 function25, Function3 function3, float f11, float f12, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        J0(g0Var, function2, v4Var, f10, function22, v4Var2, function23, v4Var3, function24, v4Var4, bVar, function25, function3, f11, f12, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x0193  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:143:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0103  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void M(@qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        long jE;
        long jG;
        int i14;
        float f11;
        int i15;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final long j12;
        final long j13;
        final float f12;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.foundation.layout.qa qaVar2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.layout.qa qaVarL;
        androidx.compose.foundation.layout.g8 g8Var3;
        androidx.compose.ui.g0 g0Var4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2144093983);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function32 = function3;
        } else {
            function32 = function3;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function32) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i16 = i11 & 2;
        if (i16 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function22 = function2;
                    i12 |= h0VarA0.t0(function22) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jE = j10;
                        int i17 = h0VarA0.U(jE) ? 2048 : 1024;
                        i12 |= i17;
                    } else {
                        jE = j10;
                    }
                    i12 |= i17;
                } else {
                    jE = j10;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        jG = j11;
                        int i18 = h0VarA0.U(jG) ? 16384 : 8192;
                        i12 |= i18;
                    } else {
                        jG = j11;
                    }
                    i12 |= i18;
                } else {
                    jG = j11;
                }
                i14 = i11 & 32;
                if (i14 == 0) {
                    if ((196608 & i10) == 0) {
                        f11 = f10;
                        i12 |= h0VarA0.R(f11) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.M(g8Var) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) == 0) {
                        i12 |= ((i11 & 128) == 0 && h0VarA0.M(qaVar)) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        g0Var3 = g0Var2;
                        function23 = function22;
                        j12 = jE;
                        j13 = jG;
                        f12 = f11;
                        g8Var2 = g8Var;
                        qaVar2 = qaVar;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i16 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if (i13 != 0) {
                                function22 = null;
                            }
                            if ((i11 & 8) != 0) {
                                jE = q2.f26280a.e(h0VarA0, 6);
                                i12 &= -7169;
                            }
                            if ((i11 & 16) != 0) {
                                jG = r6.g(jE, h0VarA0, (i12 >> 9) & 14);
                                i12 &= -57345;
                            }
                            if (i14 != 0) {
                                f11 = q2.f26280a.f();
                            }
                            androidx.compose.foundation.layout.g8 g8VarG = i15 != 0 ? q2.f26280a.g() : g8Var;
                            if ((i11 & 128) != 0) {
                                i12 &= -29360129;
                                g8Var3 = g8VarG;
                                g0Var4 = g0Var2;
                                qaVarL = q2.f26280a.l(h0VarA0, 6);
                                long j14 = jE;
                                long j15 = jG;
                                float f13 = f11;
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24 = function22;
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-2144093983, i12, -1, "androidx.compose.material3.BottomAppBar (AppBar.kt:1044)");
                                }
                                h0Var2 = h0VarA0;
                                O(function32, g0Var4, function24, j14, j15, f13, g8Var3, qaVarL, null, h0Var2, (i12 & 14) | 100663296 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (i12 & 29360128), 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                                function23 = function24;
                                j12 = j14;
                                j13 = j15;
                                f12 = f13;
                                g8Var2 = g8Var3;
                                qaVar2 = qaVarL;
                            } else {
                                qaVarL = qaVar;
                                g8Var3 = g8VarG;
                            }
                        } else {
                            h0VarA0.E();
                            if ((i11 & 8) != 0) {
                                i12 &= -7169;
                            }
                            if ((i11 & 16) != 0) {
                                i12 &= -57345;
                            }
                            if ((i11 & 128) != 0) {
                                i12 &= -29360129;
                            }
                            g8Var3 = g8Var;
                            qaVarL = qaVar;
                        }
                        g0Var4 = g0Var2;
                        long j142 = jE;
                        long j152 = jG;
                        float f132 = f11;
                        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function242 = function22;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        h0Var2 = h0VarA0;
                        O(function32, g0Var4, function242, j142, j152, f132, g8Var3, qaVarL, null, h0Var2, (i12 & 14) | 100663296 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168) | (57344 & i12) | (458752 & i12) | (3670016 & i12) | (i12 & 29360128), 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var4;
                        function23 = function242;
                        j12 = j142;
                        j13 = j152;
                        f12 = f132;
                        g8Var2 = g8Var3;
                        qaVar2 = qaVarL;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.u0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return p1.X(function3, g0Var3, function23, j12, j13, f12, g8Var2, qaVar2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= n.c.f61245m;
                f11 = f10;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function22 = function2;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 == 0) {
            }
            f11 = f10;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function22 = function2;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 == 0) {
        }
        f11 = f10;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bf  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0107  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void N(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m r2 r2Var, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        androidx.compose.ui.g0 g0Var2;
        int i12;
        long jE;
        long jG;
        float f11;
        int i13;
        androidx.compose.foundation.layout.g8 g8VarG;
        androidx.compose.foundation.layout.qa qaVarL;
        int i14;
        androidx.compose.runtime.h0 h0Var2;
        final r2 r2Var2;
        final androidx.compose.ui.g0 g0Var3;
        final long j12;
        final long j13;
        final float f12;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.foundation.layout.qa qaVar2;
        androidx.compose.runtime.o7 o7VarC0;
        r2 r2Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1562683362);
        int i15 = i11 & 1;
        if (i15 != 0) {
            i12 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i12 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                jE = j10;
                int i16 = h0VarA0.U(jE) ? 32 : 16;
                i12 |= i16;
            } else {
                jE = j10;
            }
            i12 |= i16;
        } else {
            jE = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                jG = j11;
                int i17 = h0VarA0.U(jG) ? 256 : 128;
                i12 |= i17;
            } else {
                jG = j11;
            }
            i12 |= i17;
        } else {
            jG = j11;
        }
        int i18 = i11 & 8;
        if (i18 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                f11 = f10;
                i12 |= h0VarA0.R(f11) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    g8VarG = g8Var;
                    i12 |= h0VarA0.M(g8VarG) ? 16384 : 8192;
                }
                if ((196608 & i10) == 0) {
                    if ((i11 & 32) == 0) {
                        qaVarL = qaVar;
                        int i19 = h0VarA0.M(qaVarL) ? 131072 : 65536;
                        i12 |= i19;
                    } else {
                        qaVarL = qaVar;
                    }
                    i12 |= i19;
                } else {
                    qaVarL = qaVar;
                }
                i14 = i11 & 64;
                if (i14 != 0) {
                    i12 |= 1572864;
                } else if ((i10 & 1572864) == 0) {
                    i12 |= h0VarA0.M(r2Var) ? 1048576 : 524288;
                }
                if ((i11 & 128) == 0) {
                    if ((i10 & 12582912) == 0) {
                        i12 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                    }
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                        h0Var2 = h0VarA0;
                        h0Var2.E();
                        r2Var2 = r2Var;
                        g0Var3 = g0Var2;
                        j12 = jE;
                        j13 = jG;
                        f12 = f11;
                        g8Var2 = g8VarG;
                        qaVar2 = qaVarL;
                    } else {
                        h0VarA0.u0();
                        if ((i10 & 1) == 0 || h0VarA0.H()) {
                            if (i15 != 0) {
                                g0Var2 = androidx.compose.ui.g0.O;
                            }
                            if ((i11 & 2) != 0) {
                                jE = q2.f26280a.e(h0VarA0, 6);
                                i12 &= -113;
                            }
                            if ((i11 & 4) != 0) {
                                jG = r6.g(jE, h0VarA0, (i12 >> 3) & 14);
                                i12 &= -897;
                            }
                            if (i18 != 0) {
                                f11 = q2.f26280a.f();
                            }
                            if (i13 != 0) {
                                g8VarG = q2.f26280a.g();
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                                qaVarL = q2.f26280a.l(h0VarA0, 6);
                            }
                            if (i14 != 0) {
                                r2Var3 = null;
                            }
                            long j14 = jE;
                            long j15 = jG;
                            float f13 = f11;
                            androidx.compose.foundation.layout.g8 g8Var3 = g8VarG;
                            androidx.compose.foundation.layout.qa qaVar3 = qaVarL;
                            androidx.compose.ui.g0 g0Var4 = g0Var2;
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1562683362, i12, -1, "androidx.compose.material3.BottomAppBar (AppBar.kt:1226)");
                            }
                            int i20 = i12 << 6;
                            h0Var2 = h0VarA0;
                            P(c0.j.f67337a.c(), androidx.compose.foundation.layout.t.f10416a.w(), g0Var4, j14, j15, f13, g8Var3, qaVar3, r2Var3, function3, h0Var2, (i20 & 896) | 54 | (i20 & 7168) | (57344 & i20) | (458752 & i20) | (3670016 & i20) | (29360128 & i20) | (234881024 & i20) | (i20 & androidx.media3.common.z.J), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            j12 = j14;
                            j13 = j15;
                            f12 = f13;
                            g8Var2 = g8Var3;
                            qaVar2 = qaVar3;
                            r2Var2 = r2Var3;
                        } else {
                            h0VarA0.E();
                            if ((i11 & 2) != 0) {
                                i12 &= -113;
                            }
                            if ((i11 & 4) != 0) {
                                i12 &= -897;
                            }
                            if ((i11 & 32) != 0) {
                                i12 &= -458753;
                            }
                        }
                        r2Var3 = r2Var;
                        long j142 = jE;
                        long j152 = jG;
                        float f132 = f11;
                        androidx.compose.foundation.layout.g8 g8Var32 = g8VarG;
                        androidx.compose.foundation.layout.qa qaVar32 = qaVarL;
                        androidx.compose.ui.g0 g0Var42 = g0Var2;
                        h0VarA0.i0();
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        int i202 = i12 << 6;
                        h0Var2 = h0VarA0;
                        P(c0.j.f67337a.c(), androidx.compose.foundation.layout.t.f10416a.w(), g0Var42, j142, j152, f132, g8Var32, qaVar32, r2Var3, function3, h0Var2, (i202 & 896) | 54 | (i202 & 7168) | (57344 & i202) | (458752 & i202) | (3670016 & i202) | (29360128 & i202) | (234881024 & i202) | (i202 & androidx.media3.common.z.J), 0);
                        if (androidx.compose.runtime.j0.G()) {
                        }
                        g0Var3 = g0Var42;
                        j12 = j142;
                        j13 = j152;
                        f12 = f132;
                        g8Var2 = g8Var32;
                        qaVar2 = qaVar32;
                        r2Var2 = r2Var3;
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                        ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.y0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return p1.Y(g0Var3, j12, j13, f12, g8Var2, qaVar2, r2Var2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                            }
                        });
                        return;
                    }
                    return;
                }
                i12 |= 12582912;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g8VarG = g8Var;
            if ((196608 & i10) == 0) {
            }
            i14 = i11 & 64;
            if (i14 != 0) {
            }
            if ((i11 & 128) == 0) {
            }
            if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        f11 = f10;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        g8VarG = g8Var;
        if ((196608 & i10) == 0) {
        }
        i14 = i11 & 64;
        if (i14 != 0) {
        }
        if ((i11 & 128) == 0) {
        }
        if (h0VarA0.r((i12 & 4793491) == 4793490, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:158:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f7  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable][androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void O(@qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, long j10, long j11, float f10, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m r2 r2Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22;
        long jE;
        long jG;
        int i14;
        float f11;
        int i15;
        int i16;
        int i17;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        final long j12;
        final long j13;
        final float f12;
        final androidx.compose.foundation.layout.g8 g8Var2;
        final androidx.compose.foundation.layout.qa qaVar2;
        final r2 r2Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.layout.qa qaVarL;
        r2 r2Var3;
        float f13;
        androidx.compose.foundation.layout.g8 g8Var3;
        androidx.compose.foundation.layout.qa qaVar3;
        int i18;
        androidx.compose.ui.g0 g0Var3;
        long j14;
        long j15;
        int i19;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(272234465);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.t0(function3) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        int i20 = i11 & 2;
        if (i20 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(g0Var) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function22 = function2;
                    i12 |= h0VarA0.t0(function22) ? 256 : 128;
                }
                if ((i10 & 3072) == 0) {
                    if ((i11 & 8) == 0) {
                        jE = j10;
                        int i21 = h0VarA0.U(jE) ? 2048 : 1024;
                        i12 |= i21;
                    } else {
                        jE = j10;
                    }
                    i12 |= i21;
                } else {
                    jE = j10;
                }
                if ((i10 & 24576) == 0) {
                    if ((i11 & 16) == 0) {
                        jG = j11;
                        int i22 = h0VarA0.U(jG) ? 16384 : 8192;
                        i12 |= i22;
                    } else {
                        jG = j11;
                    }
                    i12 |= i22;
                } else {
                    jG = j11;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else {
                    if ((196608 & i10) == 0) {
                        f11 = f10;
                        i12 |= h0VarA0.R(f11) ? 131072 : 65536;
                    }
                    i15 = i11 & 64;
                    if (i15 == 0) {
                        i12 |= 1572864;
                    } else if ((i10 & 1572864) == 0) {
                        i12 |= h0VarA0.M(g8Var) ? 1048576 : 524288;
                    }
                    if ((i10 & 12582912) == 0) {
                        i12 |= ((i11 & 128) == 0 && h0VarA0.M(qaVar)) ? 8388608 : 4194304;
                    }
                    i16 = i11 & 256;
                    if (i16 != 0) {
                        if ((i10 & 100663296) == 0) {
                            i17 = i16;
                            i12 |= h0VarA0.M(r2Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var4 = i20 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if (i13 != 0) {
                                    function22 = null;
                                }
                                if ((i11 & 8) != 0) {
                                    jE = q2.f26280a.e(h0VarA0, 6);
                                    i12 &= -7169;
                                }
                                if ((i11 & 16) != 0) {
                                    jG = r6.g(jE, h0VarA0, (i12 >> 9) & 14);
                                    i12 &= -57345;
                                }
                                float f14 = i14 != 0 ? q2.f26280a.f() : f11;
                                androidx.compose.foundation.layout.g8 g8VarG = i15 != 0 ? q2.f26280a.g() : g8Var;
                                if ((i11 & 128) != 0) {
                                    qaVarL = q2.f26280a.l(h0VarA0, 6);
                                    i12 &= -29360129;
                                } else {
                                    qaVarL = qaVar;
                                }
                                r2Var3 = i17 == 0 ? r2Var : null;
                                f13 = f14;
                                g8Var3 = g8VarG;
                                qaVar3 = qaVarL;
                                i18 = 12582912;
                                g0Var3 = g0Var4;
                                j14 = jE;
                                j15 = jG;
                                i19 = 272234465;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 8) != 0) {
                                    i12 &= -7169;
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 128) != 0) {
                                    i12 &= -29360129;
                                }
                                g0Var3 = g0Var;
                                g8Var3 = g8Var;
                                qaVar3 = qaVar;
                                r2Var3 = r2Var;
                                f13 = f11;
                                i18 = 12582912;
                                i19 = 272234465;
                                j14 = jE;
                                j15 = jG;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i19, i12, -1, "androidx.compose.material3.BottomAppBar (AppBar.kt:1110)");
                            }
                            int i23 = ((i12 >> 3) & 14) | i18;
                            int i24 = i12 >> 6;
                            h0Var2 = h0VarA0;
                            N(g0Var3, j14, j15, f13, g8Var3, qaVar3, r2Var3, androidx.compose.runtime.internal.a0.e(-1943077286, true, new a(function3, function22), h0VarA0, 54), h0Var2, i23 | (i24 & org.objectweb.asm.w.Y1) | (i24 & 896) | (i24 & 7168) | (57344 & i24) | (458752 & i24) | (i24 & 3670016), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            function23 = function22;
                            g0Var2 = g0Var3;
                            j12 = j14;
                            j13 = j15;
                            f12 = f13;
                            g8Var2 = g8Var3;
                            qaVar2 = qaVar3;
                            r2Var2 = r2Var3;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var2 = g0Var;
                            function23 = function22;
                            j12 = jE;
                            j13 = jG;
                            f12 = f11;
                            g8Var2 = g8Var;
                            qaVar2 = qaVar;
                            r2Var2 = r2Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.k0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p1.Z(function3, g0Var2, function23, j12, j13, f12, g8Var2, qaVar2, r2Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 100663296;
                    i17 = i16;
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                f11 = f10;
                i15 = i11 & 64;
                if (i15 == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i16 = i11 & 256;
                if (i16 != 0) {
                }
                i17 = i16;
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function22 = function2;
            if ((i10 & 3072) == 0) {
            }
            if ((i10 & 24576) == 0) {
            }
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            f11 = f10;
            i15 = i11 & 64;
            if (i15 == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i16 = i11 & 256;
            if (i16 != 0) {
            }
            i17 = i16;
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function22 = function2;
        if ((i10 & 3072) == 0) {
        }
        if ((i10 & 24576) == 0) {
        }
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        f11 = f10;
        i15 = i11 & 64;
        if (i15 == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i16 = i11 & 256;
        if (i16 != 0) {
        }
        i17 = i16;
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x013c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x0242  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:153:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x010e  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void P(final float f10, final t.e eVar, androidx.compose.ui.g0 g0Var, final long j10, final long j11, final float f11, final androidx.compose.foundation.layout.g8 g8Var, final androidx.compose.foundation.layout.qa qaVar, final r2 r2Var, final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        float f12;
        int i12;
        t.e eVar2;
        androidx.compose.ui.g0 g0Var2;
        long j12;
        float f13;
        androidx.compose.foundation.layout.g8 g8Var2;
        androidx.compose.foundation.layout.qa qaVar2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0VarG;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-141162176);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            f12 = f10;
        } else {
            f12 = f10;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.R(f12) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
            eVar2 = eVar;
        } else {
            eVar2 = eVar;
            if ((i10 & 48) == 0) {
                i12 |= h0VarA0.M(eVar2) ? 32 : 16;
            }
        }
        int i13 = i11 & 4;
        if (i13 != 0) {
            i12 |= androidx.media3.exoplayer.i5.R0;
        } else {
            if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
            }
            if ((i11 & 8) == 0) {
                i12 |= 3072;
            } else if ((i10 & 3072) == 0) {
                i12 |= h0VarA0.U(j10) ? 2048 : 1024;
            }
            if ((i11 & 16) == 0) {
                i12 |= 24576;
                j12 = j11;
            } else {
                j12 = j11;
                if ((i10 & 24576) == 0) {
                    i12 |= h0VarA0.U(j12) ? 16384 : 8192;
                }
            }
            if ((i11 & 32) == 0) {
                i12 |= n.c.f61245m;
                f13 = f11;
            } else {
                f13 = f11;
                if ((i10 & n.c.f61245m) == 0) {
                    i12 |= h0VarA0.R(f13) ? 131072 : 65536;
                }
            }
            if ((i11 & 64) == 0) {
                i12 |= 1572864;
            } else {
                if ((i10 & 1572864) == 0) {
                    g8Var2 = g8Var;
                    i12 |= h0VarA0.M(g8Var2) ? 1048576 : 524288;
                }
                if ((i11 & 128) != 0) {
                    i12 |= 12582912;
                } else {
                    if ((i10 & 12582912) == 0) {
                        qaVar2 = qaVar;
                        i12 |= h0VarA0.M(qaVar2) ? 8388608 : 4194304;
                    }
                    if ((i11 & 256) == 0) {
                        i12 |= 100663296;
                    } else {
                        if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.M(r2Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i11 & 512) == 0) {
                            if ((i10 & 805306368) == 0) {
                                i12 |= h0VarA0.t0(function3) ? 536870912 : 268435456;
                            }
                            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var3 = g0Var2;
                            } else {
                                androidx.compose.ui.g0 g0Var4 = i13 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-141162176, i12, -1, "androidx.compose.material3.BottomAppBarLayout (AppBar.kt:1330)");
                                }
                                final r2 r2Var2 = !Q(g1(h0VarA0, 0)) ? r2Var : null;
                                if (r2Var2 == null || r2Var2.b()) {
                                    h0VarA0.N(-587975934);
                                    h0VarA0.J();
                                    g0VarG = androidx.compose.ui.g0.O;
                                } else {
                                    h0VarA0.N(-588583503);
                                    g0.a aVar = androidx.compose.ui.g0.O;
                                    androidx.compose.foundation.gestures.u3 u3Var = androidx.compose.foundation.gestures.u3.Vertical;
                                    boolean zM = h0VarA0.M(r2Var2);
                                    Object objR0 = h0VarA0.r0();
                                    if (zM || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR0 = new Function1() { // from class: androidx.compose.material3.h0
                                            @Override // kotlin.jvm.functions.Function1
                                            public final Object invoke(Object obj) {
                                                return p1.R(r2Var2, ((Float) obj).floatValue());
                                            }
                                        };
                                        h0VarA0.h0(objR0);
                                    }
                                    androidx.compose.foundation.gestures.x2 x2VarH = androidx.compose.foundation.gestures.u2.h((Function1) objR0, h0VarA0, 0);
                                    boolean zM2 = h0VarA0.M(r2Var2);
                                    Object objR02 = h0VarA0.r0();
                                    if (zM2 || objR02 == androidx.compose.runtime.h0.f30440a.a()) {
                                        objR02 = new c(r2Var2, null);
                                        h0VarA0.h0(objR02);
                                    }
                                    g0VarG = androidx.compose.foundation.gestures.u2.g(aVar, x2VarH, u3Var, false, null, false, null, (Function3) objR02, false, 188, null);
                                    h0VarA0.J();
                                }
                                androidx.compose.ui.graphics.j5 j5VarI = dx.i(c0.j.f67337a.d(), h0VarA0, 6);
                                boolean zM3 = h0VarA0.M(r2Var2);
                                int i14 = i12;
                                Object objR03 = h0VarA0.r0();
                                if (zM3 || objR03 == androidx.compose.runtime.h0.f30440a.a()) {
                                    objR03 = new Function3() { // from class: androidx.compose.material3.i0
                                        @Override // kotlin.jvm.functions.Function3
                                        public final Object r(Object obj, Object obj2, Object obj3) {
                                            return p1.S(r2Var2, (androidx.compose.ui.layout.h1) obj, (androidx.compose.ui.layout.e1) obj2, (androidx.compose.ui.unit.c) obj3);
                                        }
                                    };
                                    h0VarA0.h0(objR03);
                                }
                                int i15 = i14 >> 3;
                                h0Var2 = h0VarA0;
                                t10.c(androidx.compose.ui.layout.v0.a(g0Var4, (Function3) objR03).w3(g0VarG), j5VarI, j10, j12, f13, 0.0f, null, androidx.compose.runtime.internal.a0.e(1054101083, true, new b(qaVar2, f12, g8Var2, eVar2, function3), h0VarA0, 54), h0Var2, (i15 & 896) | 12582912 | (i15 & 7168) | (i15 & 57344), 96);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                g0Var3 = g0Var4;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.j0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return p1.U(f10, eVar, g0Var3, j10, j11, f11, g8Var, qaVar, r2Var, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 805306368;
                        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    if ((i11 & 512) == 0) {
                    }
                    if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                qaVar2 = qaVar;
                if ((i11 & 256) == 0) {
                }
                if ((i11 & 512) == 0) {
                }
                if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            g8Var2 = g8Var;
            if ((i11 & 128) != 0) {
            }
            qaVar2 = qaVar;
            if ((i11 & 256) == 0) {
            }
            if ((i11 & 512) == 0) {
            }
            if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        if ((i11 & 8) == 0) {
        }
        if ((i11 & 16) == 0) {
        }
        if ((i11 & 32) == 0) {
        }
        if ((i11 & 64) == 0) {
        }
        g8Var2 = g8Var;
        if ((i11 & 128) != 0) {
        }
        qaVar2 = qaVar;
        if ((i11 & 256) == 0) {
        }
        if ((i11 & 512) == 0) {
        }
        if (h0VarA0.r((i12 & 306783379) == 306783378, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    private static final boolean Q(androidx.compose.runtime.d9<Boolean> d9Var) {
        return d9Var.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit R(r2 r2Var, float f10) {
        u2 state = r2Var.getState();
        state.c(state.d() - f10);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.layout.g1 S(r2 r2Var, androidx.compose.ui.layout.h1 h1Var, androidx.compose.ui.layout.e1 e1Var, androidx.compose.ui.unit.c cVar) {
        u2 state;
        u2 state2;
        final androidx.compose.ui.layout.t2 t2VarZ0 = e1Var.Z0(cVar.x());
        if (r2Var != null && (state2 = r2Var.getState()) != null) {
            state2.g(-t2VarZ0.t1());
        }
        float fT1 = t2VarZ0.t1() + ((r2Var == null || (state = r2Var.getState()) == null) ? 0.0f : state.d());
        return androidx.compose.ui.layout.h1.h8(h1Var, t2VarZ0.w1(), MathKt.L0(fT1 >= 0.0f ? fT1 : 0.0f), null, new Function1() { // from class: androidx.compose.material3.f1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return p1.T(t2VarZ0, (t2.a) obj);
            }
        }, 4, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit T(androidx.compose.ui.layout.t2 t2Var, t2.a aVar) {
        t2.a.P(aVar, t2Var, 0, 0, 0.0f, 4, null);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit U(float f10, t.e eVar, androidx.compose.ui.g0 g0Var, long j10, long j11, float f11, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.layout.qa qaVar, r2 r2Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        P(f10, eVar, g0Var, j10, j11, f11, g8Var, qaVar, r2Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.compose.ui.g0 U0(androidx.compose.ui.g0 g0Var, da0 da0Var) {
        final ga0 state;
        androidx.compose.ui.g0 g0VarA;
        return (da0Var == null || (state = da0Var.getState()) == null || (g0VarA = androidx.compose.ui.layout.h2.a(g0Var, new Function1() { // from class: androidx.compose.material3.q0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return p1.V0(state, (androidx.compose.ui.unit.v) obj);
            }
        })) == null) ? g0Var : g0VarA;
    }

    @qd.l
    @af
    public static final u2 V(float f10, float f11, float f12) {
        return new v2(f10, f11, f12);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit V0(ga0 ga0Var, androidx.compose.ui.unit.v vVar) {
        ga0Var.m(-(((int) (vVar.q() & 4294967295L)) - ga0Var.h()));
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit W(androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.layout.qa qaVar, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        L(g0Var, j10, j11, f10, g8Var, qaVar, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static final float W0() {
        return f25754b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit X(Function3 function3, androidx.compose.ui.g0 g0Var, Function2 function2, long j10, long j11, float f10, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.layout.qa qaVar, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        M(function3, g0Var, function2, j10, j11, f10, g8Var, qaVar, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<hy> X0() {
        return f25757e;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Y(androidx.compose.ui.g0 g0Var, long j10, long j11, float f10, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.layout.qa qaVar, r2 r2Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        N(g0Var, j10, j11, f10, g8Var, qaVar, r2Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    public static /* synthetic */ void Y0() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit Z(Function3 function3, androidx.compose.ui.g0 g0Var, Function2 function2, long j10, long j11, float f10, androidx.compose.foundation.layout.g8 g8Var, androidx.compose.foundation.layout.qa qaVar, r2 r2Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        O(function3, g0Var, function2, j10, j11, f10, g8Var, qaVar, r2Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.runtime.g6<ia0> Z0() {
        return f25758f;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dd  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of CenterAlignedTopAppBar with expandedHeight parameter")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void a0(final Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function2 function23;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2 function2Y;
        int i14;
        Function3 function3N;
        androidx.compose.foundation.layout.qa qaVarW;
        v90 v90VarD;
        int i15;
        da0 da0Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2 function24;
        final Function3 function32;
        final androidx.compose.foundation.layout.qa qaVar2;
        final v90 v90Var2;
        final da0 da0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        v90 v90Var3;
        da0 da0Var4;
        Function3 function33;
        androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.ui.g0 g0Var4;
        Function2 function25;
        int i16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(603182999);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function23) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function2Y = function22;
                    i12 |= h0VarA0.t0(function2Y) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function3N = function3;
                        i12 |= h0VarA0.t0(function3N) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            qaVarW = qaVar;
                            int i18 = h0VarA0.M(qaVarW) ? 16384 : 8192;
                            i12 |= i18;
                        } else {
                            qaVarW = qaVar;
                        }
                        i12 |= i18;
                    } else {
                        qaVarW = qaVar;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            v90VarD = v90Var;
                            int i19 = h0VarA0.M(v90VarD) ? 131072 : 65536;
                            i12 |= i19;
                        } else {
                            v90VarD = v90Var;
                        }
                        i12 |= i19;
                    } else {
                        v90VarD = v90Var;
                    }
                    i15 = i11 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i10) == 0) {
                            da0Var2 = da0Var;
                            i12 |= h0VarA0.M(da0Var2) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    function2Y = s6.f27009a.y();
                                }
                                if (i14 != 0) {
                                    function3N = s6.f27009a.n();
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                    v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                }
                                if (i15 != 0) {
                                    da0Var4 = null;
                                    qaVar3 = qaVarW;
                                    v90Var3 = v90VarD;
                                    function25 = function2Y;
                                    function33 = function3N;
                                    g0Var4 = g0Var5;
                                } else {
                                    v90Var3 = v90VarD;
                                    da0Var4 = da0Var2;
                                    function33 = function3N;
                                    qaVar3 = qaVarW;
                                    g0Var4 = g0Var5;
                                    function25 = function2Y;
                                }
                                i16 = 603182999;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                }
                                v90Var3 = v90VarD;
                                da0Var4 = da0Var2;
                                i16 = 603182999;
                                function33 = function3N;
                                qaVar3 = qaVarW;
                                g0Var4 = g0Var2;
                                function25 = function2Y;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i16, i12, -1, "androidx.compose.material3.CenterAlignedTopAppBar (AppBar.kt:291)");
                            }
                            float fV = aa0.f20216a.v();
                            int i20 = (i12 & 14) | 24576 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168);
                            int i21 = i12 << 3;
                            h0Var2 = h0VarA0;
                            c0(function23, g0Var4, function25, function33, fV, qaVar3, v90Var3, da0Var4, h0Var2, i20 | (458752 & i21) | (3670016 & i21) | (i21 & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            function24 = function25;
                            function32 = function33;
                            qaVar2 = qaVar3;
                            v90Var2 = v90Var3;
                            da0Var3 = da0Var4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            function24 = function2Y;
                            function32 = function3N;
                            qaVar2 = qaVarW;
                            v90Var2 = v90VarD;
                            da0Var3 = da0Var2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.e0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p1.b0(function2, g0Var3, function24, function32, qaVar2, v90Var2, da0Var3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    da0Var2 = da0Var;
                    if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function3N = function3;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                }
                da0Var2 = da0Var;
                if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function2Y = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function3N = function3;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            da0Var2 = da0Var;
            if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function2Y = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function3N = function3;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        da0Var2 = da0Var;
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    public static /* synthetic */ void a1() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit b0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        a0(function2, g0Var, function22, function3, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    @qd.l
    public static final androidx.compose.animation.core.e0 b1() {
        return f25759g;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0106  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void c0(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m v90 v90Var, @qd.m da0 da0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2B;
        int i14;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3O;
        int i15;
        float fV;
        androidx.compose.foundation.layout.qa qaVarW;
        v90 v90VarD;
        int i16;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final float f11;
        final androidx.compose.foundation.layout.qa qaVar2;
        final v90 v90Var2;
        final da0 da0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        int i19;
        da0 da0Var3;
        androidx.compose.ui.g0 g0Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        float f12;
        androidx.compose.foundation.layout.qa qaVar3;
        v90 v90Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-302230691);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function23) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i20 = i11 & 2;
        if (i20 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function2B = function22;
                    i12 |= h0VarA0.t0(function2B) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function3O = function3;
                        i12 |= h0VarA0.t0(function3O) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 == 0) {
                        i12 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            fV = f10;
                            i12 |= h0VarA0.R(fV) ? 16384 : 8192;
                        }
                        if ((196608 & i10) == 0) {
                            if ((i11 & 32) == 0) {
                                qaVarW = qaVar;
                                int i21 = h0VarA0.M(qaVarW) ? 131072 : 65536;
                                i12 |= i21;
                            } else {
                                qaVarW = qaVar;
                            }
                            i12 |= i21;
                        } else {
                            qaVarW = qaVar;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i11 & 64) == 0) {
                                v90VarD = v90Var;
                                int i22 = h0VarA0.M(v90VarD) ? 1048576 : 524288;
                                i12 |= i22;
                            } else {
                                v90VarD = v90Var;
                            }
                            i12 |= i22;
                        } else {
                            v90VarD = v90Var;
                        }
                        i16 = i11 & 128;
                        if (i16 == 0) {
                            if ((i10 & 12582912) == 0) {
                                i17 = i16;
                                i12 |= h0VarA0.M(da0Var) ? 8388608 : 4194304;
                            }
                            i18 = i12;
                            if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var3 = g0Var2;
                                function24 = function2B;
                                function32 = function3O;
                                f11 = fV;
                                qaVar2 = qaVarW;
                                v90Var2 = v90VarD;
                                da0Var2 = da0Var;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i20 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    if (i13 != 0) {
                                        function2B = s6.f27009a.B();
                                    }
                                    if (i14 != 0) {
                                        function3O = s6.f27009a.o();
                                    }
                                    if (i15 != 0) {
                                        fV = aa0.f20216a.v();
                                    }
                                    if ((i11 & 32) != 0) {
                                        i19 = i18 & (-458753);
                                        qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                    } else {
                                        i19 = i18;
                                    }
                                    if ((i11 & 64) != 0) {
                                        i19 &= -3670017;
                                        v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                    }
                                    if (i17 != 0) {
                                        g0Var4 = g0Var5;
                                        da0Var3 = null;
                                    } else {
                                        da0Var3 = da0Var;
                                        g0Var4 = g0Var5;
                                    }
                                    function25 = function2B;
                                    function33 = function3O;
                                    f12 = fV;
                                    qaVar3 = qaVarW;
                                    v90Var3 = v90VarD;
                                } else {
                                    h0VarA0.E();
                                    int i23 = (i11 & 32) != 0 ? i18 & (-458753) : i18;
                                    if ((i11 & 64) != 0) {
                                        i23 &= -3670017;
                                    }
                                    da0Var3 = da0Var;
                                    g0Var4 = g0Var2;
                                    function25 = function2B;
                                    function33 = function3O;
                                    qaVar3 = qaVarW;
                                    v90Var3 = v90VarD;
                                    i19 = i23;
                                    f12 = fV;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(-302230691, i19, -1, "androidx.compose.material3.CenterAlignedTopAppBar (AppBar.kt:349)");
                                }
                                androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.e.f67012a.c(), h0VarA0, 6);
                                androidx.compose.ui.text.v4.f37127d.getClass();
                                androidx.compose.ui.text.v4 v4Var = androidx.compose.ui.text.v4.f37129f;
                                e.b bVarM = androidx.compose.ui.e.f31990a.m();
                                androidx.compose.ui.unit.i.f37235b.getClass();
                                int i24 = i19 << 12;
                                h0Var2 = h0VarA0;
                                u0(g0Var4, function23, v4VarE, null, v4Var, bVarM, function25, function33, (androidx.compose.ui.unit.i.l(f12, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(f12, androidx.compose.ui.unit.i.f37237d)) ? aa0.f20216a.v() : f12, qaVar3, v90Var3, da0Var3, h0Var2, ((i19 >> 3) & 14) | 224256 | ((i19 << 3) & org.objectweb.asm.w.Y1) | (3670016 & i24) | (29360128 & i24) | (i24 & androidx.media3.common.z.J), (i19 >> 18) & 126, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                f11 = f12;
                                g0Var3 = g0Var4;
                                function24 = function25;
                                function32 = function33;
                                qaVar2 = qaVar3;
                                v90Var2 = v90Var3;
                                da0Var2 = da0Var3;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.z0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return p1.d0(function2, g0Var3, function24, function32, f11, qaVar2, v90Var2, da0Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 12582912;
                        i17 = i16;
                        i18 = i12;
                        if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    fV = f10;
                    if ((196608 & i10) == 0) {
                    }
                    if ((1572864 & i10) == 0) {
                    }
                    i16 = i11 & 128;
                    if (i16 == 0) {
                    }
                    i17 = i16;
                    i18 = i12;
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function3O = function3;
                i15 = i11 & 16;
                if (i15 == 0) {
                }
                fV = f10;
                if ((196608 & i10) == 0) {
                }
                if ((1572864 & i10) == 0) {
                }
                i16 = i11 & 128;
                if (i16 == 0) {
                }
                i17 = i16;
                i18 = i12;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function2B = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function3O = function3;
            i15 = i11 & 16;
            if (i15 == 0) {
            }
            fV = f10;
            if ((196608 & i10) == 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            i16 = i11 & 128;
            if (i16 == 0) {
            }
            i17 = i16;
            i18 = i12;
            if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function2B = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function3O = function3;
        i15 = i11 & 16;
        if (i15 == 0) {
        }
        fV = f10;
        if ((196608 & i10) == 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        i16 = i11 & 128;
        if (i16 == 0) {
        }
        i17 = i16;
        i18 = i12;
        if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    @af
    public static final u2 c1(final float f10, final float f11, final float f12, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = -3.4028235E38f;
        }
        if ((i11 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f12 = 0.0f;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1420874240, i10, -1, "androidx.compose.material3.rememberBottomAppBarState (AppBar.kt:2234)");
        }
        Object[] objArr = new Object[0];
        androidx.compose.runtime.saveable.d0<u2, ?> d0VarE = u2.f27684a.e();
        boolean z10 = true;
        boolean z11 = ((((i10 & 14) ^ 6) > 4 && h0Var.R(f10)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.R(f11)) || (i10 & 48) == 32);
        if ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0Var.R(f12)) && (i10 & androidx.media3.exoplayer.i5.R0) != 256) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.material3.m1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return p1.m(f10, f11, f12);
                }
            };
            h0Var.h0(objR0);
        }
        u2 u2Var = (u2) androidx.compose.runtime.saveable.j.l(objArr, d0VarE, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return u2Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit d0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, float f10, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        c0(function2, g0Var, function22, function3, f10, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final u2 d1(float f10, float f11, float f12) {
        return new v2(f10, f11, f12);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x011e  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:166:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fe  */
    @androidx.compose.runtime.r(scheme = "[androidx.compose.ui.UiComposable[androidx.compose.ui.UiComposable]]")
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void e0(@qd.m androidx.compose.ui.g0 g0Var, long j10, long j11, @qd.m androidx.compose.foundation.layout.g8 g8Var, @qd.m t.e eVar, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m r2 r2Var, @qd.l final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        int i12;
        long jE;
        long jG;
        androidx.compose.foundation.layout.g8 g8Var2;
        int i13;
        t.e eVar2;
        int i14;
        int i15;
        int i16;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var2;
        final androidx.compose.foundation.layout.qa qaVar2;
        final long j12;
        final long j13;
        final androidx.compose.foundation.layout.g8 g8Var3;
        final t.e eVar3;
        final float f11;
        final r2 r2Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.ui.g0 g0Var3;
        float fH;
        androidx.compose.foundation.layout.qa qaVarL;
        r2 r2Var3;
        androidx.compose.foundation.layout.qa qaVar3;
        long j14;
        long j15;
        androidx.compose.foundation.layout.g8 g8Var4;
        t.e eVar4;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1717957447);
        int i17 = i11 & 1;
        if (i17 != 0) {
            i12 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i12 = (h0VarA0.M(g0Var) ? 4 : 2) | i10;
        } else {
            i12 = i10;
        }
        if ((i10 & 48) == 0) {
            if ((i11 & 2) == 0) {
                jE = j10;
                int i18 = h0VarA0.U(jE) ? 32 : 16;
                i12 |= i18;
            } else {
                jE = j10;
            }
            i12 |= i18;
        } else {
            jE = j10;
        }
        if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
            if ((i11 & 4) == 0) {
                jG = j11;
                int i19 = h0VarA0.U(jG) ? 256 : 128;
                i12 |= i19;
            } else {
                jG = j11;
            }
            i12 |= i19;
        } else {
            jG = j11;
        }
        int i20 = i11 & 8;
        if (i20 != 0) {
            i12 |= 3072;
        } else {
            if ((i10 & 3072) == 0) {
                g8Var2 = g8Var;
                i12 |= h0VarA0.M(g8Var2) ? 2048 : 1024;
            }
            i13 = i11 & 16;
            if (i13 == 0) {
                i12 |= 24576;
            } else {
                if ((i10 & 24576) == 0) {
                    eVar2 = eVar;
                    i12 |= h0VarA0.M(eVar2) ? 16384 : 8192;
                }
                i14 = i11 & 32;
                if (i14 != 0) {
                    i12 |= n.c.f61245m;
                } else if ((i10 & n.c.f61245m) == 0) {
                    i12 |= h0VarA0.R(f10) ? 131072 : 65536;
                }
                if ((i10 & 1572864) == 0) {
                    i12 |= ((i11 & 64) == 0 && h0VarA0.M(qaVar)) ? 1048576 : 524288;
                }
                i15 = i11 & 128;
                if (i15 != 0) {
                    i12 |= 12582912;
                } else {
                    if ((i10 & 12582912) == 0) {
                        i16 = i15;
                        i12 |= h0VarA0.M(r2Var) ? 8388608 : 4194304;
                    }
                    if ((i11 & 256) != 0) {
                        if ((i10 & 100663296) == 0) {
                            i12 |= h0VarA0.t0(function3) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                g0Var3 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var;
                                if ((i11 & 2) != 0) {
                                    jE = q2.f26280a.e(h0VarA0, 6);
                                    i12 &= -113;
                                }
                                if ((i11 & 4) != 0) {
                                    jG = r6.g(jE, h0VarA0, (i12 >> 3) & 14);
                                    i12 &= -897;
                                }
                                androidx.compose.foundation.layout.g8 g8VarI = i20 != 0 ? q2.f26280a.i() : g8Var2;
                                t.e eVarK = i13 != 0 ? q2.f26280a.k() : eVar2;
                                fH = i14 != 0 ? q2.f26280a.h() : f10;
                                if ((i11 & 64) != 0) {
                                    qaVarL = q2.f26280a.l(h0VarA0, 6);
                                    i12 &= -3670017;
                                } else {
                                    qaVarL = qaVar;
                                }
                                if (i16 != 0) {
                                    qaVar3 = qaVarL;
                                    j14 = jE;
                                    j15 = jG;
                                    g8Var4 = g8VarI;
                                    eVar4 = eVarK;
                                    r2Var3 = null;
                                } else {
                                    r2Var3 = r2Var;
                                    qaVar3 = qaVarL;
                                    j14 = jE;
                                    j15 = jG;
                                    g8Var4 = g8VarI;
                                    eVar4 = eVarK;
                                }
                            } else {
                                h0VarA0.E();
                                if ((i11 & 2) != 0) {
                                    i12 &= -113;
                                }
                                if ((i11 & 4) != 0) {
                                    i12 &= -897;
                                }
                                if ((i11 & 64) != 0) {
                                    i12 &= -3670017;
                                }
                                g0Var3 = g0Var;
                                fH = f10;
                                qaVar3 = qaVar;
                                r2Var3 = r2Var;
                                j14 = jE;
                                j15 = jG;
                                g8Var4 = g8Var2;
                                eVar4 = eVar2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1717957447, i12, -1, "androidx.compose.material3.FlexibleBottomAppBar (AppBar.kt:1297)");
                            }
                            float fH2 = ((Float.floatToRawIntBits(fH) & Integer.MAX_VALUE) >= 2139095040 || Float.isNaN(fH) || androidx.compose.ui.unit.i.f(fH, (float) 0) <= 0) ? q2.f26280a.h() : fH;
                            float fC = c0.f.f67055a.c();
                            int i21 = i12 << 6;
                            int i22 = ((i12 >> 9) & org.objectweb.asm.w.Y1) | n.c.f61245m | (i21 & 896) | (i21 & 7168) | (i21 & 57344) | (3670016 & (i12 << 9));
                            int i23 = i12 << 3;
                            androidx.compose.ui.g0 g0Var4 = g0Var3;
                            h0Var2 = h0VarA0;
                            P(fH2, eVar4, g0Var4, j14, j15, fC, g8Var4, qaVar3, r2Var3, function3, h0Var2, i22 | (29360128 & i23) | (234881024 & i23) | (i23 & androidx.media3.common.z.J), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            f11 = fH;
                            eVar3 = eVar4;
                            g0Var2 = g0Var4;
                            j12 = j14;
                            j13 = j15;
                            g8Var3 = g8Var4;
                            qaVar2 = qaVar3;
                            r2Var2 = r2Var3;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var2 = g0Var;
                            qaVar2 = qaVar;
                            j12 = jE;
                            j13 = jG;
                            g8Var3 = g8Var2;
                            eVar3 = eVar2;
                            f11 = f10;
                            r2Var2 = r2Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.o0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p1.f0(g0Var2, j12, j13, g8Var3, eVar3, f11, qaVar2, r2Var2, function3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 100663296;
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                i16 = i15;
                if ((i11 & 256) != 0) {
                }
                if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            eVar2 = eVar;
            i14 = i11 & 32;
            if (i14 != 0) {
            }
            if ((i10 & 1572864) == 0) {
            }
            i15 = i11 & 128;
            if (i15 != 0) {
            }
            i16 = i15;
            if ((i11 & 256) != 0) {
            }
            if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g8Var2 = g8Var;
        i13 = i11 & 16;
        if (i13 == 0) {
        }
        eVar2 = eVar;
        i14 = i11 & 32;
        if (i14 != 0) {
        }
        if ((i10 & 1572864) == 0) {
        }
        i15 = i11 & 128;
        if (i15 != 0) {
        }
        i16 = i15;
        if ((i11 & 256) != 0) {
        }
        if (h0VarA0.r((i12 & 38347923) != 38347922, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @qd.l
    @androidx.compose.runtime.q
    public static final ga0 e1(final float f10, final float f11, final float f12, @qd.m androidx.compose.runtime.h0 h0Var, int i10, int i11) {
        if ((i11 & 1) != 0) {
            f10 = -3.4028235E38f;
        }
        if ((i11 & 2) != 0) {
            f11 = 0.0f;
        }
        if ((i11 & 4) != 0) {
            f12 = 0.0f;
        }
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(1801969826, i10, -1, "androidx.compose.material3.rememberTopAppBarState (AppBar.kt:1857)");
        }
        Object[] objArr = new Object[0];
        ga0.f22195d.getClass();
        androidx.compose.runtime.saveable.d0 d0Var = ga0.f22197f;
        boolean z10 = true;
        boolean z11 = ((((i10 & 14) ^ 6) > 4 && h0Var.R(f10)) || (i10 & 6) == 4) | ((((i10 & org.objectweb.asm.w.Y1) ^ 48) > 32 && h0Var.R(f11)) || (i10 & 48) == 32);
        if ((((i10 & 896) ^ androidx.media3.exoplayer.i5.R0) <= 256 || !h0Var.R(f12)) && (i10 & androidx.media3.exoplayer.i5.R0) != 256) {
            z10 = false;
        }
        boolean z12 = z11 | z10;
        Object objR0 = h0Var.r0();
        if (z12 || objR0 == androidx.compose.runtime.h0.f30440a.a()) {
            objR0 = new Function0() { // from class: androidx.compose.material3.n1
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return p1.w(f10, f11, f12);
                }
            };
            h0Var.h0(objR0);
        }
        ga0 ga0Var = (ga0) androidx.compose.runtime.saveable.j.l(objArr, d0Var, (Function0) objR0, h0Var, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return ga0Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit f0(androidx.compose.ui.g0 g0Var, long j10, long j11, androidx.compose.foundation.layout.g8 g8Var, t.e eVar, float f10, androidx.compose.foundation.layout.qa qaVar, r2 r2Var, Function3 function3, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        e0(g0Var, j10, j11, g8Var, eVar, f10, qaVar, r2Var, function3, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    private static final ga0 f1(float f10, float f11, float f12) {
        return new ga0(f10, f11, f12);
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010e  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void g0(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m e.b bVar, float f10, float f11, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m v90 v90Var, @qd.m da0 da0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i16;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i17;
        int i18;
        float fP;
        int i19;
        int i20;
        int i21;
        androidx.compose.runtime.h0 h0Var2;
        final e.b bVar2;
        final v90 v90Var2;
        final float f12;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final float f13;
        final androidx.compose.foundation.layout.qa qaVar2;
        final da0 da0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        float fN;
        androidx.compose.foundation.layout.qa qaVarW;
        v90 v90VarD;
        da0 da0Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        e.b bVar3;
        androidx.compose.foundation.layout.qa qaVar3;
        v90 v90Var3;
        androidx.compose.ui.g0 g0Var4;
        float fP2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1104319839);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i22 = i12 & 2;
        if (i22 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function24 = function22;
                    i13 |= h0VarA0.t0(function24) ? 256 : 128;
                }
                i15 = i12 & 8;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function25 = function23;
                        i13 |= h0VarA0.t0(function25) ? 2048 : 1024;
                    }
                    i16 = i12 & 16;
                    if (i16 != 0) {
                        if ((i10 & 24576) == 0) {
                            function32 = function3;
                            i13 |= h0VarA0.t0(function32) ? 16384 : 8192;
                        }
                        i17 = i12 & 32;
                        if (i17 != 0) {
                            i13 |= n.c.f61245m;
                        } else if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.M(bVar) ? 131072 : 65536;
                        }
                        i18 = i12 & 64;
                        if (i18 != 0) {
                            i13 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.R(f10) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            if ((i12 & 128) == 0) {
                                fP = f11;
                                int i23 = h0VarA0.R(fP) ? 8388608 : 4194304;
                                i13 |= i23;
                            } else {
                                fP = f11;
                            }
                            i13 |= i23;
                        } else {
                            fP = f11;
                        }
                        if ((i10 & 100663296) == 0) {
                            i13 |= ((i12 & 256) == 0 && h0VarA0.M(qaVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i10 & 805306368) == 0) {
                            i13 |= ((i12 & 512) == 0 && h0VarA0.M(v90Var)) ? 536870912 : 268435456;
                        }
                        i19 = i12 & 1024;
                        if (i19 != 0) {
                            i20 = i19;
                            i21 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            i20 = i19;
                            i21 = i11 | (h0VarA0.M(da0Var) ? 4 : 2);
                        } else {
                            i20 = i19;
                            i21 = i11;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i22 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i14 != 0) {
                                    function24 = null;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2R = i15 != 0 ? s6.f27009a.r() : function25;
                                Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3H = i16 != 0 ? s6.f27009a.h() : function32;
                                e.b bVarU = i17 != 0 ? androidx.compose.ui.e.f31990a.u() : bVar;
                                fN = i18 != 0 ? aa0.f20216a.n() : f10;
                                if ((i12 & 128) != 0) {
                                    fP = function24 != null ? aa0.f20216a.p() : aa0.f20216a.q();
                                    i13 &= -29360129;
                                }
                                if ((i12 & 256) != 0) {
                                    qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                    i13 &= -234881025;
                                } else {
                                    qaVarW = qaVar;
                                }
                                if ((i12 & 512) != 0) {
                                    v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                    i13 &= -1879048193;
                                } else {
                                    v90VarD = v90Var;
                                }
                                da0Var3 = i20 != 0 ? null : da0Var;
                                function28 = function2R;
                                function34 = function3H;
                                bVar3 = bVarU;
                                qaVar3 = qaVarW;
                                v90Var3 = v90VarD;
                                g0Var4 = g0Var5;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                if ((i12 & 256) != 0) {
                                    i13 &= -234881025;
                                }
                                if ((i12 & 512) != 0) {
                                    i13 &= -1879048193;
                                }
                                bVar3 = bVar;
                                qaVar3 = qaVar;
                                v90Var3 = v90Var;
                                da0Var3 = da0Var;
                                function28 = function25;
                                function34 = function32;
                                fN = f10;
                                g0Var4 = g0Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(1104319839, i13, i21, "androidx.compose.material3.LargeFlexibleTopAppBar (AppBar.kt:858)");
                            }
                            c0.a aVar = c0.a.f66617a;
                            androidx.compose.ui.text.v4 v4VarE = ma0.e(aVar.d(), h0VarA0, 6);
                            c0.e eVar = c0.e.f67012a;
                            androidx.compose.ui.text.v4 v4VarE2 = ma0.e(eVar.c(), h0VarA0, 6);
                            float f14 = f25761i;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2P = function24 == null ? s6.f27009a.p() : function24;
                            androidx.compose.ui.text.v4 v4VarE3 = ma0.e(aVar.c(), h0VarA0, 6);
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2A = function24 == null ? s6.f27009a.a() : function24;
                            androidx.compose.ui.text.v4 v4VarE4 = ma0.e(eVar.b(), h0VarA0, 6);
                            androidx.compose.ui.unit.i.f37235b.getClass();
                            float fN2 = (androidx.compose.ui.unit.i.l(fN, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(fN, androidx.compose.ui.unit.i.f37237d)) ? aa0.f20216a.n() : fN;
                            if (androidx.compose.ui.unit.i.l(fP, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(fP, androidx.compose.ui.unit.i.f37237d)) {
                                fP2 = function24 != null ? aa0.f20216a.p() : aa0.f20216a.q();
                            } else {
                                fP2 = fP;
                            }
                            int i24 = ((i13 >> 3) & 14) | 3072 | ((i13 << 3) & org.objectweb.asm.w.Y1) | ((i13 << 12) & 57344);
                            int i25 = i13 >> 6;
                            int i26 = ((i13 >> 15) & 14) | (i25 & org.objectweb.asm.w.Y1) | (i25 & 896);
                            int i27 = i13 >> 9;
                            h0Var2 = h0VarA0;
                            J0(g0Var4, function2, v4VarE, f14, function2, v4VarE2, function2P, v4VarE3, function2A, v4VarE4, bVar3, function28, function34, fN2, fP2, qaVar3, v90Var3, da0Var3, h0Var2, i24, i26 | (458752 & i27) | (i27 & 3670016) | ((i21 << 21) & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            f12 = fP;
                            function26 = function24;
                            f13 = fN;
                            g0Var3 = g0Var4;
                            bVar2 = bVar3;
                            function27 = function28;
                            function33 = function34;
                            qaVar2 = qaVar3;
                            v90Var2 = v90Var3;
                            da0Var2 = da0Var3;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            bVar2 = bVar;
                            v90Var2 = v90Var;
                            f12 = fP;
                            g0Var3 = g0Var2;
                            function26 = function24;
                            function27 = function25;
                            function33 = function32;
                            f13 = f10;
                            qaVar2 = qaVar;
                            da0Var2 = da0Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.g0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p1.h0(function2, g0Var3, function26, function27, function33, bVar2, f13, f12, qaVar2, v90Var2, da0Var2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 24576;
                    function32 = function3;
                    i17 = i12 & 32;
                    if (i17 != 0) {
                    }
                    i18 = i12 & 64;
                    if (i18 != 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    if ((i10 & 100663296) == 0) {
                    }
                    if ((i10 & 805306368) == 0) {
                    }
                    i19 = i12 & 1024;
                    if (i19 != 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function25 = function23;
                i16 = i12 & 16;
                if (i16 != 0) {
                }
                function32 = function3;
                i17 = i12 & 32;
                if (i17 != 0) {
                }
                i18 = i12 & 64;
                if (i18 != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                i19 = i12 & 1024;
                if (i19 != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function24 = function22;
            i15 = i12 & 8;
            if (i15 != 0) {
            }
            function25 = function23;
            i16 = i12 & 16;
            if (i16 != 0) {
            }
            function32 = function3;
            i17 = i12 & 32;
            if (i17 != 0) {
            }
            i18 = i12 & 64;
            if (i18 != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            i19 = i12 & 1024;
            if (i19 != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        function24 = function22;
        i15 = i12 & 8;
        if (i15 != 0) {
        }
        function25 = function23;
        i16 = i12 & 16;
        if (i16 != 0) {
        }
        function32 = function3;
        i17 = i12 & 32;
        if (i17 != 0) {
        }
        i18 = i12 & 64;
        if (i18 != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i19 = i12 & 1024;
        if (i19 != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    @androidx.compose.runtime.q
    private static final androidx.compose.runtime.d9<Boolean> g1(androidx.compose.runtime.h0 h0Var, int i10) {
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.Q(-1660719518, i10, -1, "androidx.compose.material3.rememberTouchExplorationService (AppBar.kt:3498)");
        }
        androidx.compose.runtime.d9<Boolean> d9VarN = androidx.compose.material3.internal.h.n(true, false, false, h0Var, 438, 0);
        if (androidx.compose.runtime.j0.G()) {
            androidx.compose.runtime.j0.P();
        }
        return d9VarN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit h0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, Function3 function3, e.b bVar, float f10, float f11, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        g0(function2, g0Var, function22, function23, function3, bVar, f10, f11, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object h1(ga0 ga0Var, float f10, androidx.compose.animation.core.g0<Float> g0Var, androidx.compose.animation.core.n<Float> nVar, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
        h hVar;
        final Ref.FloatRef floatRef;
        androidx.compose.animation.core.n<Float> nVar2;
        Ref.FloatRef floatRef2;
        final ga0 ga0Var2 = ga0Var;
        if (continuation instanceof h) {
            hVar = (h) continuation;
            int i10 = hVar.f25782e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                hVar.f25782e = i10 - Integer.MIN_VALUE;
            } else {
                hVar = new h(continuation);
            }
        }
        h hVar2 = hVar;
        Object obj = hVar2.f25781d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = hVar2.f25782e;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (ga0Var2.f() < 0.01f || ga0Var2.f() == 1.0f) {
                androidx.compose.ui.unit.d0.f37227b.getClass();
                return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.f37228c);
            }
            floatRef = new Ref.FloatRef();
            floatRef.f108333a = f10;
            if (g0Var != null && Math.abs(f10) > 1.0f) {
                final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                androidx.compose.animation.core.p pVarC = androidx.compose.animation.core.q.c(0.0f, f10, 0L, 0L, false, 28, null);
                Function1 function1 = new Function1() { // from class: androidx.compose.material3.w0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return p1.i1(floatRef3, ga0Var2, floatRef, (androidx.compose.animation.core.m) obj2);
                    }
                };
                hVar2.f25778a = ga0Var2;
                nVar2 = nVar;
                hVar2.f25779b = nVar2;
                hVar2.f25780c = floatRef;
                hVar2.f25782e = 1;
                if (androidx.compose.animation.core.h3.z(pVarC, g0Var, false, function1, hVar2, 2, null) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            nVar2 = nVar;
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                floatRef2 = (Ref.FloatRef) hVar2.f25778a;
                ResultKt.n(obj);
                floatRef = floatRef2;
                return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.e0.a(0.0f, floatRef.f108333a));
            }
            Ref.FloatRef floatRef4 = (Ref.FloatRef) hVar2.f25780c;
            androidx.compose.animation.core.n<Float> nVar3 = (androidx.compose.animation.core.n) hVar2.f25779b;
            ga0 ga0Var3 = (ga0) hVar2.f25778a;
            ResultKt.n(obj);
            floatRef = floatRef4;
            nVar2 = nVar3;
            ga0Var2 = ga0Var3;
        }
        androidx.compose.animation.core.n<Float> nVar4 = nVar2;
        if (nVar4 != null && ga0Var2.h() < 0.0f && ga0Var2.h() > ga0Var2.i()) {
            androidx.compose.animation.core.p pVarC2 = androidx.compose.animation.core.q.c(ga0Var2.h(), 0.0f, 0L, 0L, false, 30, null);
            Float f11 = new Float(ga0Var2.f() < 0.5f ? 0.0f : ga0Var2.i());
            Function1 function12 = new Function1() { // from class: androidx.compose.material3.x0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return p1.j1(ga0Var2, (androidx.compose.animation.core.m) obj2);
                }
            };
            hVar2.f25778a = floatRef;
            hVar2.f25779b = null;
            hVar2.f25780c = null;
            hVar2.f25782e = 2;
            if (androidx.compose.animation.core.h3.D(pVarC2, f11, nVar4, false, function12, hVar2, 4, null) != coroutineSingletons) {
                floatRef2 = floatRef;
                floatRef = floatRef2;
            }
            return coroutineSingletons;
        }
        return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.e0.a(0.0f, floatRef.f108333a));
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dd  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of LargeTopAppBar with collapsedHeight and expandedHeight parameters")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void i0(final Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function2 function23;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2 function2Q;
        int i14;
        Function3 function3W;
        androidx.compose.foundation.layout.qa qaVarW;
        v90 v90VarD;
        int i15;
        da0 da0Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2 function24;
        final Function3 function32;
        final androidx.compose.foundation.layout.qa qaVar2;
        final v90 v90Var2;
        final da0 da0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        v90 v90Var3;
        da0 da0Var4;
        int i16;
        Function3 function33;
        androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.ui.g0 g0Var4;
        Function2 function25;
        int i17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-330927229);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function23) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function2Q = function22;
                    i12 |= h0VarA0.t0(function2Q) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function3W = function3;
                        i12 |= h0VarA0.t0(function3W) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            qaVarW = qaVar;
                            int i19 = h0VarA0.M(qaVarW) ? 16384 : 8192;
                            i12 |= i19;
                        } else {
                            qaVarW = qaVar;
                        }
                        i12 |= i19;
                    } else {
                        qaVarW = qaVar;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            v90VarD = v90Var;
                            int i20 = h0VarA0.M(v90VarD) ? 131072 : 65536;
                            i12 |= i20;
                        } else {
                            v90VarD = v90Var;
                        }
                        i12 |= i20;
                    } else {
                        v90VarD = v90Var;
                    }
                    i15 = i11 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i10) == 0) {
                            da0Var2 = da0Var;
                            i12 |= h0VarA0.M(da0Var2) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    function2Q = s6.f27009a.q();
                                }
                                if (i14 != 0) {
                                    function3W = s6.f27009a.w();
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                    v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                }
                                if (i15 != 0) {
                                    da0Var4 = null;
                                    v90Var3 = v90VarD;
                                } else {
                                    v90Var3 = v90VarD;
                                    da0Var4 = da0Var2;
                                }
                                i16 = 6;
                                function33 = function3W;
                                qaVar3 = qaVarW;
                                g0Var4 = g0Var5;
                                function25 = function2Q;
                                i17 = -330927229;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                }
                                v90Var3 = v90VarD;
                                da0Var4 = da0Var2;
                                i16 = 6;
                                i17 = -330927229;
                                function33 = function3W;
                                qaVar3 = qaVarW;
                                g0Var4 = g0Var2;
                                function25 = function2Q;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i17, i12, -1, "androidx.compose.material3.LargeTopAppBar (AppBar.kt:696)");
                            }
                            aa0 aa0Var = aa0.f20216a;
                            float fN = aa0Var.n();
                            float fO = aa0Var.o();
                            int i21 = (i12 & 14) | 221184 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168);
                            int i22 = i12 << i16;
                            h0Var2 = h0VarA0;
                            k0(function23, g0Var4, function25, function33, fN, fO, qaVar3, v90Var3, da0Var4, h0Var2, i21 | (3670016 & i22) | (29360128 & i22) | (i22 & 234881024), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            function24 = function25;
                            function32 = function33;
                            qaVar2 = qaVar3;
                            v90Var2 = v90Var3;
                            da0Var3 = da0Var4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            function24 = function2Q;
                            function32 = function3W;
                            qaVar2 = qaVarW;
                            v90Var2 = v90VarD;
                            da0Var3 = da0Var2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.s0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p1.j0(function2, g0Var3, function24, function32, qaVar2, v90Var2, da0Var3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    da0Var2 = da0Var;
                    if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function3W = function3;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                }
                da0Var2 = da0Var;
                if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function2Q = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function3W = function3;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            da0Var2 = da0Var;
            if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function2Q = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function3W = function3;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        da0Var2 = da0Var;
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit i1(Ref.FloatRef floatRef, ga0 ga0Var, Ref.FloatRef floatRef2, androidx.compose.animation.core.m mVar) {
        float fFloatValue = ((Number) mVar.g()).floatValue() - floatRef.f108333a;
        float fH = ga0Var.h();
        ga0Var.l(fH + fFloatValue);
        float fAbs = Math.abs(fH - ga0Var.h());
        floatRef.f108333a = ((Number) mVar.g()).floatValue();
        floatRef2.f108333a = ((Number) mVar.h()).floatValue();
        if (Math.abs(fFloatValue - fAbs) > 0.5f) {
            mVar.a();
        }
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        i0(function2, g0Var, function22, function3, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit j1(ga0 ga0Var, androidx.compose.animation.core.m mVar) {
        ga0Var.l(((Number) mVar.g()).floatValue());
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f7  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void k0(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, float f10, float f11, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m v90 v90Var, @qd.m da0 da0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2C;
        int i14;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3Z;
        int i15;
        float fN;
        int i16;
        float fO;
        int i17;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.layout.qa qaVar2;
        final da0 da0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final float f12;
        final float f13;
        final v90 v90Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.layout.qa qaVarW;
        int i20;
        v90 v90VarD;
        da0 da0Var3;
        androidx.compose.foundation.layout.qa qaVar3;
        v90 v90Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        float f14;
        androidx.compose.ui.g0 g0Var4;
        int i21;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1406602045);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function23) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i22 = i11 & 2;
        if (i22 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function2C = function22;
                    i12 |= h0VarA0.t0(function2C) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function3Z = function3;
                        i12 |= h0VarA0.t0(function3Z) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 == 0) {
                        i12 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            fN = f10;
                            i12 |= h0VarA0.R(fN) ? 16384 : 8192;
                        }
                        i16 = i11 & 32;
                        if (i16 != 0) {
                            i12 |= n.c.f61245m;
                        } else {
                            if ((196608 & i10) == 0) {
                                fO = f11;
                                i12 |= h0VarA0.R(fO) ? 131072 : 65536;
                            }
                            if ((i10 & 1572864) == 0) {
                                i12 |= ((i11 & 64) == 0 && h0VarA0.M(qaVar)) ? 1048576 : 524288;
                            }
                            if ((i10 & 12582912) == 0) {
                                i12 |= ((i11 & 128) == 0 && h0VarA0.M(v90Var)) ? 8388608 : 4194304;
                            }
                            i17 = i11 & 256;
                            if (i17 != 0) {
                                if ((i10 & 100663296) == 0) {
                                    i18 = i17;
                                    i12 |= h0VarA0.M(da0Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i19 = i12;
                                if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        if (i22 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i13 != 0) {
                                            function2C = s6.f27009a.c();
                                        }
                                        if (i14 != 0) {
                                            function3Z = s6.f27009a.z();
                                        }
                                        if (i15 != 0) {
                                            fN = aa0.f20216a.n();
                                        }
                                        if (i16 != 0) {
                                            fO = aa0.f20216a.o();
                                        }
                                        if ((i11 & 64) != 0) {
                                            qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                            i20 = i19 & (-3670017);
                                        } else {
                                            qaVarW = qaVar;
                                            i20 = i19;
                                        }
                                        if ((i11 & 128) != 0) {
                                            v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                            i20 &= -29360129;
                                        } else {
                                            v90VarD = v90Var;
                                        }
                                        if (i18 != 0) {
                                            qaVar3 = qaVarW;
                                            v90Var3 = v90VarD;
                                            function25 = function2C;
                                            da0Var3 = null;
                                        } else {
                                            da0Var3 = da0Var;
                                            qaVar3 = qaVarW;
                                            v90Var3 = v90VarD;
                                            function25 = function2C;
                                        }
                                        function33 = function3Z;
                                        f14 = fN;
                                        g0Var4 = g0Var2;
                                        i21 = i20;
                                    } else {
                                        h0VarA0.E();
                                        int i23 = (i11 & 64) != 0 ? i19 & (-3670017) : i19;
                                        if ((i11 & 128) != 0) {
                                            i23 &= -29360129;
                                        }
                                        androidx.compose.ui.g0 g0Var5 = g0Var2;
                                        i21 = i23;
                                        f14 = fN;
                                        g0Var4 = g0Var5;
                                        qaVar3 = qaVar;
                                        v90Var3 = v90Var;
                                        da0Var3 = da0Var;
                                        function25 = function2C;
                                        function33 = function3Z;
                                    }
                                    float f15 = fO;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-1406602045, i21, -1, "androidx.compose.material3.LargeTopAppBar (AppBar.kt:763)");
                                    }
                                    androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.b.f66696a.b(), h0VarA0, 6);
                                    androidx.compose.ui.text.v4 v4VarE2 = ma0.e(c0.e.f67012a.c(), h0VarA0, 6);
                                    float f16 = f25761i;
                                    androidx.compose.ui.text.v4.f37127d.getClass();
                                    androidx.compose.ui.text.v4 v4Var = androidx.compose.ui.text.v4.f37129f;
                                    androidx.compose.ui.text.v4 v4Var2 = androidx.compose.ui.text.v4.f37129f;
                                    e.b bVarU = androidx.compose.ui.e.f31990a.u();
                                    androidx.compose.ui.unit.i.f37235b.getClass();
                                    int i24 = i21 >> 3;
                                    h0Var2 = h0VarA0;
                                    J0(g0Var4, function23, v4VarE, f16, function2, v4VarE2, null, v4Var, null, v4Var2, bVarU, function25, function33, (androidx.compose.ui.unit.i.l(f14, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(f14, androidx.compose.ui.unit.i.f37237d)) ? aa0.f20216a.n() : f14, (androidx.compose.ui.unit.i.l(f15, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(f15, androidx.compose.ui.unit.i.f37237d)) ? aa0.f20216a.o() : f15, qaVar3, v90Var3, da0Var3, h0Var2, (i24 & 14) | 920128512 | ((i21 << 3) & org.objectweb.asm.w.Y1) | ((i21 << 12) & 57344), 6 | (i24 & org.objectweb.asm.w.Y1) | (i24 & 896) | (458752 & i24) | (3670016 & i24) | (29360128 & i24), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    f12 = f14;
                                    f13 = f15;
                                    g0Var3 = g0Var4;
                                    function24 = function25;
                                    function32 = function33;
                                    qaVar2 = qaVar3;
                                    v90Var2 = v90Var3;
                                    da0Var2 = da0Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    qaVar2 = qaVar;
                                    da0Var2 = da0Var;
                                    g0Var3 = g0Var2;
                                    function24 = function2C;
                                    function32 = function3Z;
                                    f12 = fN;
                                    f13 = fO;
                                    v90Var2 = v90Var;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.t0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return p1.l0(function2, g0Var3, function24, function32, f12, f13, qaVar2, v90Var2, da0Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i12 |= 100663296;
                            i18 = i17;
                            i19 = i12;
                            if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        fO = f11;
                        if ((i10 & 1572864) == 0) {
                        }
                        if ((i10 & 12582912) == 0) {
                        }
                        i17 = i11 & 256;
                        if (i17 != 0) {
                        }
                        i18 = i17;
                        i19 = i12;
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    fN = f10;
                    i16 = i11 & 32;
                    if (i16 != 0) {
                    }
                    fO = f11;
                    if ((i10 & 1572864) == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    i17 = i11 & 256;
                    if (i17 != 0) {
                    }
                    i18 = i17;
                    i19 = i12;
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function3Z = function3;
                i15 = i11 & 16;
                if (i15 == 0) {
                }
                fN = f10;
                i16 = i11 & 32;
                if (i16 != 0) {
                }
                fO = f11;
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i17 = i11 & 256;
                if (i17 != 0) {
                }
                i18 = i17;
                i19 = i12;
                if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function2C = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function3Z = function3;
            i15 = i11 & 16;
            if (i15 == 0) {
            }
            fN = f10;
            i16 = i11 & 32;
            if (i16 != 0) {
            }
            fO = f11;
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i17 = i11 & 256;
            if (i17 != 0) {
            }
            i18 = i17;
            i19 = i12;
            if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function2C = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function3Z = function3;
        i15 = i11 & 16;
        if (i15 == 0) {
        }
        fN = f10;
        i16 = i11 & 32;
        if (i16 != 0) {
        }
        fO = f11;
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i17 = i11 & 256;
        if (i17 != 0) {
        }
        i18 = i17;
        i19 = i12;
        if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object k1(u2 u2Var, float f10, androidx.compose.animation.core.g0<Float> g0Var, androidx.compose.animation.core.n<Float> nVar, Continuation<? super androidx.compose.ui.unit.d0> continuation) {
        i iVar;
        final Ref.FloatRef floatRef;
        androidx.compose.animation.core.n<Float> nVar2;
        Ref.FloatRef floatRef2;
        final u2 u2Var2 = u2Var;
        if (continuation instanceof i) {
            iVar = (i) continuation;
            int i10 = iVar.f25787e;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                iVar.f25787e = i10 - Integer.MIN_VALUE;
            } else {
                iVar = new i(continuation);
            }
        }
        i iVar2 = iVar;
        Object obj = iVar2.f25786d;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i11 = iVar2.f25787e;
        if (i11 == 0) {
            ResultKt.n(obj);
            if (u2Var2.a() < 0.01f || u2Var2.a() == 1.0f) {
                androidx.compose.ui.unit.d0.f37227b.getClass();
                return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.d0.f37228c);
            }
            floatRef = new Ref.FloatRef();
            floatRef.f108333a = f10;
            if (g0Var != null && Math.abs(f10) > 1.0f) {
                final Ref.FloatRef floatRef3 = new Ref.FloatRef();
                androidx.compose.animation.core.p pVarC = androidx.compose.animation.core.q.c(0.0f, f10, 0L, 0L, false, 28, null);
                Function1 function1 = new Function1() { // from class: androidx.compose.material3.b1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return p1.l1(floatRef3, u2Var2, floatRef, (androidx.compose.animation.core.m) obj2);
                    }
                };
                iVar2.f25783a = u2Var2;
                nVar2 = nVar;
                iVar2.f25784b = nVar2;
                iVar2.f25785c = floatRef;
                iVar2.f25787e = 1;
                if (androidx.compose.animation.core.h3.z(pVarC, g0Var, false, function1, iVar2, 2, null) != coroutineSingletons) {
                }
                return coroutineSingletons;
            }
            nVar2 = nVar;
        } else {
            if (i11 != 1) {
                if (i11 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                floatRef2 = (Ref.FloatRef) iVar2.f25783a;
                ResultKt.n(obj);
                floatRef = floatRef2;
                return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.e0.a(0.0f, floatRef.f108333a));
            }
            Ref.FloatRef floatRef4 = (Ref.FloatRef) iVar2.f25785c;
            androidx.compose.animation.core.n<Float> nVar3 = (androidx.compose.animation.core.n) iVar2.f25784b;
            u2 u2Var3 = (u2) iVar2.f25783a;
            ResultKt.n(obj);
            floatRef = floatRef4;
            nVar2 = nVar3;
            u2Var2 = u2Var3;
        }
        androidx.compose.animation.core.n<Float> nVar4 = nVar2;
        if (nVar4 != null && u2Var2.d() < 0.0f && u2Var2.d() > u2Var2.b()) {
            androidx.compose.animation.core.p pVarC2 = androidx.compose.animation.core.q.c(u2Var2.d(), 0.0f, 0L, 0L, false, 30, null);
            Float f11 = new Float(u2Var2.a() < 0.5f ? 0.0f : u2Var2.b());
            Function1 function12 = new Function1() { // from class: androidx.compose.material3.c1
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return p1.m1(u2Var2, (androidx.compose.animation.core.m) obj2);
                }
            };
            iVar2.f25783a = floatRef;
            iVar2.f25784b = null;
            iVar2.f25785c = null;
            iVar2.f25787e = 2;
            if (androidx.compose.animation.core.h3.D(pVarC2, f11, nVar4, false, function12, iVar2, 4, null) != coroutineSingletons) {
                floatRef2 = floatRef;
                floatRef = floatRef2;
            }
            return coroutineSingletons;
        }
        return androidx.compose.ui.unit.d0.b(androidx.compose.ui.unit.e0.a(0.0f, floatRef.f108333a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, float f10, float f11, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        k0(function2, g0Var, function22, function3, f10, f11, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit l1(Ref.FloatRef floatRef, u2 u2Var, Ref.FloatRef floatRef2, androidx.compose.animation.core.m mVar) {
        float fFloatValue = ((Number) mVar.g()).floatValue() - floatRef.f108333a;
        float fD = u2Var.d();
        u2Var.c(fD + fFloatValue);
        float fAbs = Math.abs(fD - u2Var.d());
        floatRef.f108333a = ((Number) mVar.g()).floatValue();
        floatRef2.f108333a = ((Number) mVar.h()).floatValue();
        if (Math.abs(fFloatValue - fAbs) > 0.5f) {
            mVar.a();
        }
        return Unit.f107790a;
    }

    public static u2 m(float f10, float f11, float f12) {
        return new v2(f10, f11, f12);
    }

    private static final hy m0() {
        return pc.f25905a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit m1(u2 u2Var, androidx.compose.animation.core.m mVar) {
        u2Var.c(((Number) mVar.g()).floatValue());
        return Unit.f107790a;
    }

    public static ia0 n() {
        return bd.f20549a;
    }

    private static final ia0 n0() {
        return bd.f20549a;
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x012c  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0132  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0163  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0174  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x0321  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x033b  */
    /* JADX WARN: Removed duplicated region for block: B:218:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010e  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void o0(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m e.b bVar, float f10, float f11, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m v90 v90Var, @qd.m da0 da0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i15;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i16;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        int i17;
        int i18;
        float fT;
        int i19;
        int i20;
        int i21;
        androidx.compose.runtime.h0 h0Var2;
        final e.b bVar2;
        final v90 v90Var2;
        final float f12;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        final float f13;
        final androidx.compose.foundation.layout.qa qaVar2;
        final da0 da0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        float fR;
        androidx.compose.foundation.layout.qa qaVarW;
        v90 v90VarD;
        da0 da0Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function28;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function34;
        e.b bVar3;
        androidx.compose.foundation.layout.qa qaVar3;
        v90 v90Var3;
        androidx.compose.ui.g0 g0Var4;
        float fT2;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1895470263);
        if ((i12 & 1) != 0) {
            i13 = i10 | 6;
        } else if ((i10 & 6) == 0) {
            i13 = (h0VarA0.t0(function2) ? 4 : 2) | i10;
        } else {
            i13 = i10;
        }
        int i22 = i12 & 2;
        if (i22 != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i13 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i14 = i12 & 4;
            if (i14 == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function24 = function22;
                    i13 |= h0VarA0.t0(function24) ? 256 : 128;
                }
                i15 = i12 & 8;
                if (i15 != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function25 = function23;
                        i13 |= h0VarA0.t0(function25) ? 2048 : 1024;
                    }
                    i16 = i12 & 16;
                    if (i16 != 0) {
                        if ((i10 & 24576) == 0) {
                            function32 = function3;
                            i13 |= h0VarA0.t0(function32) ? 16384 : 8192;
                        }
                        i17 = i12 & 32;
                        if (i17 != 0) {
                            i13 |= n.c.f61245m;
                        } else if ((i10 & n.c.f61245m) == 0) {
                            i13 |= h0VarA0.M(bVar) ? 131072 : 65536;
                        }
                        i18 = i12 & 64;
                        if (i18 != 0) {
                            i13 |= 1572864;
                        } else if ((i10 & 1572864) == 0) {
                            i13 |= h0VarA0.R(f10) ? 1048576 : 524288;
                        }
                        if ((i10 & 12582912) == 0) {
                            if ((i12 & 128) == 0) {
                                fT = f11;
                                int i23 = h0VarA0.R(fT) ? 8388608 : 4194304;
                                i13 |= i23;
                            } else {
                                fT = f11;
                            }
                            i13 |= i23;
                        } else {
                            fT = f11;
                        }
                        if ((i10 & 100663296) == 0) {
                            i13 |= ((i12 & 256) == 0 && h0VarA0.M(qaVar)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                        }
                        if ((i10 & 805306368) == 0) {
                            i13 |= ((i12 & 512) == 0 && h0VarA0.M(v90Var)) ? 536870912 : 268435456;
                        }
                        i19 = i12 & 1024;
                        if (i19 != 0) {
                            i20 = i19;
                            i21 = i11 | 6;
                        } else if ((i11 & 6) == 0) {
                            i20 = i19;
                            i21 = i11 | (h0VarA0.M(da0Var) ? 4 : 2);
                        } else {
                            i20 = i19;
                            i21 = i11;
                        }
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i22 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i14 != 0) {
                                    function24 = null;
                                }
                                Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2I = i15 != 0 ? s6.f27009a.i() : function25;
                                Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3U = i16 != 0 ? s6.f27009a.u() : function32;
                                e.b bVarU = i17 != 0 ? androidx.compose.ui.e.f31990a.u() : bVar;
                                fR = i18 != 0 ? aa0.f20216a.r() : f10;
                                if ((i12 & 128) != 0) {
                                    fT = function24 != null ? aa0.f20216a.t() : aa0.f20216a.u();
                                    i13 &= -29360129;
                                }
                                if ((i12 & 256) != 0) {
                                    qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                    i13 &= -234881025;
                                } else {
                                    qaVarW = qaVar;
                                }
                                if ((i12 & 512) != 0) {
                                    v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                    i13 &= -1879048193;
                                } else {
                                    v90VarD = v90Var;
                                }
                                da0Var3 = i20 != 0 ? null : da0Var;
                                function28 = function2I;
                                function34 = function3U;
                                bVar3 = bVarU;
                                qaVar3 = qaVarW;
                                v90Var3 = v90VarD;
                                g0Var4 = g0Var5;
                            } else {
                                h0VarA0.E();
                                if ((i12 & 128) != 0) {
                                    i13 &= -29360129;
                                }
                                if ((i12 & 256) != 0) {
                                    i13 &= -234881025;
                                }
                                if ((i12 & 512) != 0) {
                                    i13 &= -1879048193;
                                }
                                bVar3 = bVar;
                                qaVar3 = qaVar;
                                v90Var3 = v90Var;
                                da0Var3 = da0Var;
                                function28 = function25;
                                function34 = function32;
                                fR = f10;
                                g0Var4 = g0Var2;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(-1895470263, i13, i21, "androidx.compose.material3.MediumFlexibleTopAppBar (AppBar.kt:613)");
                            }
                            c0.c cVar = c0.c.f66789a;
                            androidx.compose.ui.text.v4 v4VarE = ma0.e(cVar.d(), h0VarA0, 6);
                            c0.e eVar = c0.e.f67012a;
                            androidx.compose.ui.text.v4 v4VarE2 = ma0.e(eVar.c(), h0VarA0, 6);
                            float f14 = f25760h;
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2S = function24 == null ? s6.f27009a.s() : function24;
                            androidx.compose.ui.text.v4 v4VarE3 = ma0.e(cVar.c(), h0VarA0, 6);
                            Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2J = function24 == null ? s6.f27009a.j() : function24;
                            androidx.compose.ui.text.v4 v4VarE4 = ma0.e(eVar.b(), h0VarA0, 6);
                            androidx.compose.ui.unit.i.f37235b.getClass();
                            float fR2 = (androidx.compose.ui.unit.i.l(fR, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(fR, androidx.compose.ui.unit.i.f37237d)) ? aa0.f20216a.r() : fR;
                            if (androidx.compose.ui.unit.i.l(fT, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(fT, androidx.compose.ui.unit.i.f37237d)) {
                                fT2 = function24 != null ? aa0.f20216a.t() : aa0.f20216a.u();
                            } else {
                                fT2 = fT;
                            }
                            int i24 = ((i13 >> 3) & 14) | 3072 | ((i13 << 3) & org.objectweb.asm.w.Y1) | ((i13 << 12) & 57344);
                            int i25 = i13 >> 6;
                            int i26 = ((i13 >> 15) & 14) | (i25 & org.objectweb.asm.w.Y1) | (i25 & 896);
                            int i27 = i13 >> 9;
                            h0Var2 = h0VarA0;
                            J0(g0Var4, function2, v4VarE, f14, function2, v4VarE2, function2S, v4VarE3, function2J, v4VarE4, bVar3, function28, function34, fR2, fT2, qaVar3, v90Var3, da0Var3, h0Var2, i24, i26 | (458752 & i27) | (i27 & 3670016) | ((i21 << 21) & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            f12 = fT;
                            function26 = function24;
                            f13 = fR;
                            g0Var3 = g0Var4;
                            bVar2 = bVar3;
                            function27 = function28;
                            function33 = function34;
                            qaVar2 = qaVar3;
                            v90Var2 = v90Var3;
                            da0Var2 = da0Var3;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            bVar2 = bVar;
                            v90Var2 = v90Var;
                            f12 = fT;
                            g0Var3 = g0Var2;
                            function26 = function24;
                            function27 = function25;
                            function33 = function32;
                            f13 = f10;
                            qaVar2 = qaVar;
                            da0Var2 = da0Var;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.o1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p1.p0(function2, g0Var3, function26, function27, function33, bVar2, f13, f12, qaVar2, v90Var2, da0Var2, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i13 |= 24576;
                    function32 = function3;
                    i17 = i12 & 32;
                    if (i17 != 0) {
                    }
                    i18 = i12 & 64;
                    if (i18 != 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    if ((i10 & 100663296) == 0) {
                    }
                    if ((i10 & 805306368) == 0) {
                    }
                    i19 = i12 & 1024;
                    if (i19 != 0) {
                    }
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function25 = function23;
                i16 = i12 & 16;
                if (i16 != 0) {
                }
                function32 = function3;
                i17 = i12 & 32;
                if (i17 != 0) {
                }
                i18 = i12 & 64;
                if (i18 != 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                if ((i10 & 805306368) == 0) {
                }
                i19 = i12 & 1024;
                if (i19 != 0) {
                }
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function24 = function22;
            i15 = i12 & 8;
            if (i15 != 0) {
            }
            function25 = function23;
            i16 = i12 & 16;
            if (i16 != 0) {
            }
            function32 = function3;
            i17 = i12 & 32;
            if (i17 != 0) {
            }
            i18 = i12 & 64;
            if (i18 != 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            if ((i10 & 805306368) == 0) {
            }
            i19 = i12 & 1024;
            if (i19 != 0) {
            }
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i14 = i12 & 4;
        if (i14 == 0) {
        }
        function24 = function22;
        i15 = i12 & 8;
        if (i15 != 0) {
        }
        function25 = function23;
        i16 = i12 & 16;
        if (i16 != 0) {
        }
        function32 = function3;
        i17 = i12 & 32;
        if (i17 != 0) {
        }
        i18 = i12 & 64;
        if (i18 != 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        if ((i10 & 805306368) == 0) {
        }
        i19 = i12 & 1024;
        if (i19 != 0) {
        }
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i21 & 3) == 2) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit p0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function2 function23, Function3 function3, e.b bVar, float f10, float f11, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        o0(function2, g0Var, function22, function23, function3, bVar, f10, f11, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01a4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dd  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of MediumTopAppBar with collapsedHeight and expandedHeight parameters")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void q0(final Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function2 function23;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2 function2V;
        int i14;
        Function3 function3G;
        androidx.compose.foundation.layout.qa qaVarW;
        v90 v90VarD;
        int i15;
        da0 da0Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2 function24;
        final Function3 function32;
        final androidx.compose.foundation.layout.qa qaVar2;
        final v90 v90Var2;
        final da0 da0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        v90 v90Var3;
        da0 da0Var4;
        int i16;
        Function3 function33;
        androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.ui.g0 g0Var4;
        Function2 function25;
        int i17;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-319217319);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function23) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i18 = i11 & 2;
        if (i18 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function2V = function22;
                    i12 |= h0VarA0.t0(function2V) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function3G = function3;
                        i12 |= h0VarA0.t0(function3G) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            qaVarW = qaVar;
                            int i19 = h0VarA0.M(qaVarW) ? 16384 : 8192;
                            i12 |= i19;
                        } else {
                            qaVarW = qaVar;
                        }
                        i12 |= i19;
                    } else {
                        qaVarW = qaVar;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            v90VarD = v90Var;
                            int i20 = h0VarA0.M(v90VarD) ? 131072 : 65536;
                            i12 |= i20;
                        } else {
                            v90VarD = v90Var;
                        }
                        i12 |= i20;
                    } else {
                        v90VarD = v90Var;
                    }
                    i15 = i11 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i10) == 0) {
                            da0Var2 = da0Var;
                            i12 |= h0VarA0.M(da0Var2) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i18 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    function2V = s6.f27009a.v();
                                }
                                if (i14 != 0) {
                                    function3G = s6.f27009a.g();
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                    v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                }
                                if (i15 != 0) {
                                    da0Var4 = null;
                                    v90Var3 = v90VarD;
                                } else {
                                    v90Var3 = v90VarD;
                                    da0Var4 = da0Var2;
                                }
                                i16 = 6;
                                function33 = function3G;
                                qaVar3 = qaVarW;
                                g0Var4 = g0Var5;
                                function25 = function2V;
                                i17 = -319217319;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                }
                                v90Var3 = v90VarD;
                                da0Var4 = da0Var2;
                                i16 = 6;
                                i17 = -319217319;
                                function33 = function3G;
                                qaVar3 = qaVarW;
                                g0Var4 = g0Var2;
                                function25 = function2V;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i17, i12, -1, "androidx.compose.material3.MediumTopAppBar (AppBar.kt:451)");
                            }
                            aa0 aa0Var = aa0.f20216a;
                            float fR = aa0Var.r();
                            float fS = aa0Var.s();
                            int i21 = (i12 & 14) | 221184 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168);
                            int i22 = i12 << i16;
                            h0Var2 = h0VarA0;
                            s0(function23, g0Var4, function25, function33, fR, fS, qaVar3, v90Var3, da0Var4, h0Var2, i21 | (3670016 & i22) | (29360128 & i22) | (i22 & 234881024), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            function24 = function25;
                            function32 = function33;
                            qaVar2 = qaVar3;
                            v90Var2 = v90Var3;
                            da0Var3 = da0Var4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            function24 = function2V;
                            function32 = function3G;
                            qaVar2 = qaVarW;
                            v90Var2 = v90VarD;
                            da0Var3 = da0Var2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.l1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p1.r0(function2, g0Var3, function24, function32, qaVar2, v90Var2, da0Var3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    da0Var2 = da0Var;
                    if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function3G = function3;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                }
                da0Var2 = da0Var;
                if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function2V = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function3G = function3;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            da0Var2 = da0Var;
            if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function2V = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function3G = function3;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        da0Var2 = da0Var;
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit r0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        q0(function2, g0Var, function22, function3, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:103:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:168:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00f7  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void s0(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, float f10, float f11, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m v90 v90Var, @qd.m da0 da0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2L;
        int i14;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3E;
        int i15;
        float fR;
        int i16;
        float fS;
        int i17;
        int i18;
        int i19;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.layout.qa qaVar2;
        final da0 da0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final float f12;
        final float f13;
        final v90 v90Var2;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.foundation.layout.qa qaVarW;
        int i20;
        v90 v90VarD;
        da0 da0Var3;
        androidx.compose.foundation.layout.qa qaVar3;
        v90 v90Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        float f14;
        androidx.compose.ui.g0 g0Var4;
        int i21;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-1378129383);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function23) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i22 = i11 & 2;
        if (i22 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function2L = function22;
                    i12 |= h0VarA0.t0(function2L) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function3E = function3;
                        i12 |= h0VarA0.t0(function3E) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 == 0) {
                        i12 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            fR = f10;
                            i12 |= h0VarA0.R(fR) ? 16384 : 8192;
                        }
                        i16 = i11 & 32;
                        if (i16 != 0) {
                            i12 |= n.c.f61245m;
                        } else {
                            if ((196608 & i10) == 0) {
                                fS = f11;
                                i12 |= h0VarA0.R(fS) ? 131072 : 65536;
                            }
                            if ((i10 & 1572864) == 0) {
                                i12 |= ((i11 & 64) == 0 && h0VarA0.M(qaVar)) ? 1048576 : 524288;
                            }
                            if ((i10 & 12582912) == 0) {
                                i12 |= ((i11 & 128) == 0 && h0VarA0.M(v90Var)) ? 8388608 : 4194304;
                            }
                            i17 = i11 & 256;
                            if (i17 != 0) {
                                if ((i10 & 100663296) == 0) {
                                    i18 = i17;
                                    i12 |= h0VarA0.M(da0Var) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                }
                                i19 = i12;
                                if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        if (i22 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i13 != 0) {
                                            function2L = s6.f27009a.l();
                                        }
                                        if (i14 != 0) {
                                            function3E = s6.f27009a.e();
                                        }
                                        if (i15 != 0) {
                                            fR = aa0.f20216a.r();
                                        }
                                        if (i16 != 0) {
                                            fS = aa0.f20216a.s();
                                        }
                                        if ((i11 & 64) != 0) {
                                            qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                            i20 = i19 & (-3670017);
                                        } else {
                                            qaVarW = qaVar;
                                            i20 = i19;
                                        }
                                        if ((i11 & 128) != 0) {
                                            v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                            i20 &= -29360129;
                                        } else {
                                            v90VarD = v90Var;
                                        }
                                        if (i18 != 0) {
                                            qaVar3 = qaVarW;
                                            v90Var3 = v90VarD;
                                            function25 = function2L;
                                            da0Var3 = null;
                                        } else {
                                            da0Var3 = da0Var;
                                            qaVar3 = qaVarW;
                                            v90Var3 = v90VarD;
                                            function25 = function2L;
                                        }
                                        function33 = function3E;
                                        f14 = fR;
                                        g0Var4 = g0Var2;
                                        i21 = i20;
                                    } else {
                                        h0VarA0.E();
                                        int i23 = (i11 & 64) != 0 ? i19 & (-3670017) : i19;
                                        if ((i11 & 128) != 0) {
                                            i23 &= -29360129;
                                        }
                                        androidx.compose.ui.g0 g0Var5 = g0Var2;
                                        i21 = i23;
                                        f14 = fR;
                                        g0Var4 = g0Var5;
                                        qaVar3 = qaVar;
                                        v90Var3 = v90Var;
                                        da0Var3 = da0Var;
                                        function25 = function2L;
                                        function33 = function3E;
                                    }
                                    float f15 = fS;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(-1378129383, i21, -1, "androidx.compose.material3.MediumTopAppBar (AppBar.kt:518)");
                                    }
                                    androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.d.f66867a.b(), h0VarA0, 6);
                                    androidx.compose.ui.text.v4 v4VarE2 = ma0.e(c0.e.f67012a.c(), h0VarA0, 6);
                                    float f16 = f25760h;
                                    androidx.compose.ui.text.v4.f37127d.getClass();
                                    androidx.compose.ui.text.v4 v4Var = androidx.compose.ui.text.v4.f37129f;
                                    androidx.compose.ui.text.v4 v4Var2 = androidx.compose.ui.text.v4.f37129f;
                                    e.b bVarU = androidx.compose.ui.e.f31990a.u();
                                    androidx.compose.ui.unit.i.f37235b.getClass();
                                    int i24 = i21 >> 3;
                                    h0Var2 = h0VarA0;
                                    J0(g0Var4, function23, v4VarE, f16, function2, v4VarE2, null, v4Var, null, v4Var2, bVarU, function25, function33, (androidx.compose.ui.unit.i.l(f14, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(f14, androidx.compose.ui.unit.i.f37237d)) ? aa0.f20216a.r() : f14, (androidx.compose.ui.unit.i.l(f15, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(f15, androidx.compose.ui.unit.i.f37237d)) ? aa0.f20216a.s() : f15, qaVar3, v90Var3, da0Var3, h0Var2, (i24 & 14) | 920128512 | ((i21 << 3) & org.objectweb.asm.w.Y1) | ((i21 << 12) & 57344), 6 | (i24 & org.objectweb.asm.w.Y1) | (i24 & 896) | (458752 & i24) | (3670016 & i24) | (29360128 & i24), 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    f12 = f14;
                                    f13 = f15;
                                    g0Var3 = g0Var4;
                                    function24 = function25;
                                    function32 = function33;
                                    qaVar2 = qaVar3;
                                    v90Var2 = v90Var3;
                                    da0Var2 = da0Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    qaVar2 = qaVar;
                                    da0Var2 = da0Var;
                                    g0Var3 = g0Var2;
                                    function24 = function2L;
                                    function32 = function3E;
                                    f12 = fR;
                                    f13 = fS;
                                    v90Var2 = v90Var;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.m0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return p1.t0(function2, g0Var3, function24, function32, f12, f13, qaVar2, v90Var2, da0Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i12 |= 100663296;
                            i18 = i17;
                            i19 = i12;
                            if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        fS = f11;
                        if ((i10 & 1572864) == 0) {
                        }
                        if ((i10 & 12582912) == 0) {
                        }
                        i17 = i11 & 256;
                        if (i17 != 0) {
                        }
                        i18 = i17;
                        i19 = i12;
                        if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    fR = f10;
                    i16 = i11 & 32;
                    if (i16 != 0) {
                    }
                    fS = f11;
                    if ((i10 & 1572864) == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    i17 = i11 & 256;
                    if (i17 != 0) {
                    }
                    i18 = i17;
                    i19 = i12;
                    if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function3E = function3;
                i15 = i11 & 16;
                if (i15 == 0) {
                }
                fR = f10;
                i16 = i11 & 32;
                if (i16 != 0) {
                }
                fS = f11;
                if ((i10 & 1572864) == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                i17 = i11 & 256;
                if (i17 != 0) {
                }
                i18 = i17;
                i19 = i12;
                if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function2L = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function3E = function3;
            i15 = i11 & 16;
            if (i15 == 0) {
            }
            fR = f10;
            i16 = i11 & 32;
            if (i16 != 0) {
            }
            fS = f11;
            if ((i10 & 1572864) == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            i17 = i11 & 256;
            if (i17 != 0) {
            }
            i18 = i17;
            i19 = i12;
            if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function2L = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function3E = function3;
        i15 = i11 & 16;
        if (i15 == 0) {
        }
        fR = f10;
        i16 = i11 & 32;
        if (i16 != 0) {
        }
        fS = f11;
        if ((i10 & 1572864) == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        i17 = i11 & 256;
        if (i17 != 0) {
        }
        i18 = i17;
        i19 = i12;
        if (h0VarA0.r((i12 & 38347923) != 38347922, i19 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    public static hy t() {
        return pc.f25905a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit t0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, float f10, float f11, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        s0(function2, g0Var, function22, function3, f10, f11, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x017d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0186  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x018f  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x01da  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:157:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fc  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static final void u0(androidx.compose.ui.g0 g0Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, final androidx.compose.ui.text.v4 v4Var, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, final androidx.compose.ui.text.v4 v4Var2, final e.b bVar, final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, final float f10, final androidx.compose.foundation.layout.qa qaVar, final v90 v90Var, final da0 da0Var, androidx.compose.runtime.h0 h0Var, final int i10, final int i11, final int i12) {
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        androidx.compose.ui.text.v4 v4Var3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        androidx.compose.ui.text.v4 v4Var4;
        e.b bVar2;
        float f11;
        androidx.compose.foundation.layout.qa qaVar2;
        int i14;
        int i15;
        androidx.compose.ui.g0 g0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(-2033800111);
        int i16 = i12 & 1;
        if (i16 != 0) {
            i13 = i10 | 6;
            g0Var2 = g0Var;
        } else if ((i10 & 6) == 0) {
            g0Var2 = g0Var;
            i13 = (h0VarA0.M(g0Var2) ? 4 : 2) | i10;
        } else {
            g0Var2 = g0Var;
            i13 = i10;
        }
        if ((i12 & 2) != 0) {
            i13 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function24 = function2;
                i13 |= h0VarA0.t0(function24) ? 32 : 16;
            }
            if ((i12 & 4) == 0) {
                i13 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    v4Var3 = v4Var;
                    i13 |= h0VarA0.M(v4Var3) ? 256 : 128;
                }
                if ((i12 & 8) != 0) {
                    i13 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function25 = function22;
                        i13 |= h0VarA0.t0(function25) ? 2048 : 1024;
                    }
                    if ((i12 & 16) == 0) {
                        i13 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            v4Var4 = v4Var2;
                            i13 |= h0VarA0.M(v4Var4) ? 16384 : 8192;
                        }
                        if ((i12 & 32) != 0) {
                            i13 |= n.c.f61245m;
                        } else {
                            if ((i10 & n.c.f61245m) == 0) {
                                bVar2 = bVar;
                                i13 |= h0VarA0.M(bVar2) ? 131072 : 65536;
                            }
                            if ((i12 & 64) == 0) {
                                i13 |= 1572864;
                            } else if ((i10 & 1572864) == 0) {
                                i13 |= h0VarA0.t0(function23) ? 1048576 : 524288;
                            }
                            if ((i12 & 128) == 0) {
                                i13 |= 12582912;
                            } else {
                                if ((i10 & 12582912) == 0) {
                                    i13 |= h0VarA0.t0(function3) ? 8388608 : 4194304;
                                }
                                if ((i12 & 256) != 0) {
                                    i13 |= 100663296;
                                } else {
                                    if ((i10 & 100663296) == 0) {
                                        f11 = f10;
                                        i13 |= h0VarA0.R(f11) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                                    }
                                    if ((i12 & 512) != 0) {
                                        if ((i10 & 805306368) == 0) {
                                            qaVar2 = qaVar;
                                            i13 |= h0VarA0.M(qaVar2) ? 536870912 : 268435456;
                                        }
                                        if ((i12 & 1024) != 0) {
                                            i14 = i11 | 6;
                                        } else if ((i11 & 6) == 0) {
                                            i14 = i11 | (h0VarA0.M(v90Var) ? 4 : 2);
                                        } else {
                                            i14 = i11;
                                        }
                                        if ((i12 & 2048) != 0) {
                                            i14 |= 48;
                                        } else if ((i11 & 48) == 0) {
                                            i14 |= h0VarA0.M(da0Var) ? 32 : 16;
                                        }
                                        i15 = i14;
                                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
                                            g0Var3 = i16 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                            if (androidx.compose.runtime.j0.G()) {
                                                androidx.compose.runtime.j0.Q(-2033800111, i13, i15, "androidx.compose.material3.SingleRowTopAppBar (AppBar.kt:2484)");
                                            }
                                            ((hy) h0VarA0.f0(f25757e)).a(new iy(g0Var3, function24, v4Var3, function25, v4Var4, bVar2, function23, function3, f11, qaVar2, v90Var, da0Var, null), h0VarA0, 0);
                                            if (androidx.compose.runtime.j0.G()) {
                                                androidx.compose.runtime.j0.P();
                                            }
                                        } else {
                                            h0VarA0.E();
                                            g0Var3 = g0Var2;
                                        }
                                        o7VarC0 = h0VarA0.c0();
                                        if (o7VarC0 != null) {
                                            final androidx.compose.ui.g0 g0Var4 = g0Var3;
                                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.r0
                                                @Override // kotlin.jvm.functions.Function2
                                                public final Object invoke(Object obj, Object obj2) {
                                                    return p1.v0(g0Var4, function2, v4Var, function22, v4Var2, bVar, function23, function3, f10, qaVar, v90Var, da0Var, i10, i11, i12, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                                }
                                            });
                                            return;
                                        }
                                        return;
                                    }
                                    i13 |= 805306368;
                                    qaVar2 = qaVar;
                                    if ((i12 & 1024) != 0) {
                                    }
                                    if ((i12 & 2048) != 0) {
                                    }
                                    i15 = i14;
                                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
                                    }
                                    o7VarC0 = h0VarA0.c0();
                                    if (o7VarC0 != null) {
                                    }
                                }
                                f11 = f10;
                                if ((i12 & 512) != 0) {
                                }
                                qaVar2 = qaVar;
                                if ((i12 & 1024) != 0) {
                                }
                                if ((i12 & 2048) != 0) {
                                }
                                i15 = i14;
                                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
                                }
                                o7VarC0 = h0VarA0.c0();
                                if (o7VarC0 != null) {
                                }
                            }
                            if ((i12 & 256) != 0) {
                            }
                            f11 = f10;
                            if ((i12 & 512) != 0) {
                            }
                            qaVar2 = qaVar;
                            if ((i12 & 1024) != 0) {
                            }
                            if ((i12 & 2048) != 0) {
                            }
                            i15 = i14;
                            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
                            }
                            o7VarC0 = h0VarA0.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        bVar2 = bVar;
                        if ((i12 & 64) == 0) {
                        }
                        if ((i12 & 128) == 0) {
                        }
                        if ((i12 & 256) != 0) {
                        }
                        f11 = f10;
                        if ((i12 & 512) != 0) {
                        }
                        qaVar2 = qaVar;
                        if ((i12 & 1024) != 0) {
                        }
                        if ((i12 & 2048) != 0) {
                        }
                        i15 = i14;
                        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
                        }
                        o7VarC0 = h0VarA0.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    v4Var4 = v4Var2;
                    if ((i12 & 32) != 0) {
                    }
                    bVar2 = bVar;
                    if ((i12 & 64) == 0) {
                    }
                    if ((i12 & 128) == 0) {
                    }
                    if ((i12 & 256) != 0) {
                    }
                    f11 = f10;
                    if ((i12 & 512) != 0) {
                    }
                    qaVar2 = qaVar;
                    if ((i12 & 1024) != 0) {
                    }
                    if ((i12 & 2048) != 0) {
                    }
                    i15 = i14;
                    if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
                    }
                    o7VarC0 = h0VarA0.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function25 = function22;
                if ((i12 & 16) == 0) {
                }
                v4Var4 = v4Var2;
                if ((i12 & 32) != 0) {
                }
                bVar2 = bVar;
                if ((i12 & 64) == 0) {
                }
                if ((i12 & 128) == 0) {
                }
                if ((i12 & 256) != 0) {
                }
                f11 = f10;
                if ((i12 & 512) != 0) {
                }
                qaVar2 = qaVar;
                if ((i12 & 1024) != 0) {
                }
                if ((i12 & 2048) != 0) {
                }
                i15 = i14;
                if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
                }
                o7VarC0 = h0VarA0.c0();
                if (o7VarC0 != null) {
                }
            }
            v4Var3 = v4Var;
            if ((i12 & 8) != 0) {
            }
            function25 = function22;
            if ((i12 & 16) == 0) {
            }
            v4Var4 = v4Var2;
            if ((i12 & 32) != 0) {
            }
            bVar2 = bVar;
            if ((i12 & 64) == 0) {
            }
            if ((i12 & 128) == 0) {
            }
            if ((i12 & 256) != 0) {
            }
            f11 = f10;
            if ((i12 & 512) != 0) {
            }
            qaVar2 = qaVar;
            if ((i12 & 1024) != 0) {
            }
            if ((i12 & 2048) != 0) {
            }
            i15 = i14;
            if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
            }
            o7VarC0 = h0VarA0.c0();
            if (o7VarC0 != null) {
            }
        }
        function24 = function2;
        if ((i12 & 4) == 0) {
        }
        v4Var3 = v4Var;
        if ((i12 & 8) != 0) {
        }
        function25 = function22;
        if ((i12 & 16) == 0) {
        }
        v4Var4 = v4Var2;
        if ((i12 & 32) != 0) {
        }
        bVar2 = bVar;
        if ((i12 & 64) == 0) {
        }
        if ((i12 & 128) == 0) {
        }
        if ((i12 & 256) != 0) {
        }
        f11 = f10;
        if ((i12 & 512) != 0) {
        }
        qaVar2 = qaVar;
        if ((i12 & 1024) != 0) {
        }
        if ((i12 & 2048) != 0) {
        }
        i15 = i14;
        if (h0VarA0.r(((i13 & 306783379) == 306783378 && (i15 & 19) == 18) ? false : true, i13 & 1)) {
        }
        o7VarC0 = h0VarA0.c0();
        if (o7VarC0 != null) {
        }
    }

    public static Unit v(androidx.compose.ui.semantics.k0 k0Var) {
        return Unit.f107790a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit v0(androidx.compose.ui.g0 g0Var, Function2 function2, androidx.compose.ui.text.v4 v4Var, Function2 function22, androidx.compose.ui.text.v4 v4Var2, e.b bVar, Function2 function23, Function3 function3, float f10, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, int i12, androidx.compose.runtime.h0 h0Var, int i13) {
        u0(g0Var, function2, v4Var, function22, v4Var2, bVar, function23, function3, f10, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), androidx.compose.runtime.n6.a(i11), i12);
        return Unit.f107790a;
    }

    public static ga0 w(float f10, float f11, float f12) {
        return new ga0(f10, f11, f12);
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:126:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0045  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00d4  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00dd  */
    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Deprecated in favor of TopAppBar with expandedHeight parameter")
    @androidx.compose.runtime.q
    @af
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final /* synthetic */ void w0(final Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function2 function23;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2 function2T;
        int i14;
        Function3 function3D;
        androidx.compose.foundation.layout.qa qaVarW;
        v90 v90VarD;
        int i15;
        da0 da0Var2;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2 function24;
        final Function3 function32;
        final androidx.compose.foundation.layout.qa qaVar2;
        final v90 v90Var2;
        final da0 da0Var3;
        androidx.compose.runtime.o7 o7VarC0;
        v90 v90Var3;
        da0 da0Var4;
        Function3 function33;
        androidx.compose.foundation.layout.qa qaVar3;
        androidx.compose.ui.g0 g0Var4;
        Function2 function25;
        int i16;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1788762628);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function23) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i17 = i11 & 2;
        if (i17 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function2T = function22;
                    i12 |= h0VarA0.t0(function2T) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function3D = function3;
                        i12 |= h0VarA0.t0(function3D) ? 2048 : 1024;
                    }
                    if ((i10 & 24576) != 0) {
                        if ((i11 & 16) == 0) {
                            qaVarW = qaVar;
                            int i18 = h0VarA0.M(qaVarW) ? 16384 : 8192;
                            i12 |= i18;
                        } else {
                            qaVarW = qaVar;
                        }
                        i12 |= i18;
                    } else {
                        qaVarW = qaVar;
                    }
                    if ((196608 & i10) != 0) {
                        if ((i11 & 32) == 0) {
                            v90VarD = v90Var;
                            int i19 = h0VarA0.M(v90VarD) ? 131072 : 65536;
                            i12 |= i19;
                        } else {
                            v90VarD = v90Var;
                        }
                        i12 |= i19;
                    } else {
                        v90VarD = v90Var;
                    }
                    i15 = i11 & 64;
                    if (i15 != 0) {
                        if ((1572864 & i10) == 0) {
                            da0Var2 = da0Var;
                            i12 |= h0VarA0.M(da0Var2) ? 1048576 : 524288;
                        }
                        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                            h0VarA0.u0();
                            if ((i10 & 1) == 0 || h0VarA0.H()) {
                                androidx.compose.ui.g0 g0Var5 = i17 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                if (i13 != 0) {
                                    function2T = s6.f27009a.t();
                                }
                                if (i14 != 0) {
                                    function3D = s6.f27009a.D();
                                }
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                    qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                    v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                }
                                if (i15 != 0) {
                                    da0Var4 = null;
                                    qaVar3 = qaVarW;
                                    v90Var3 = v90VarD;
                                    function25 = function2T;
                                    function33 = function3D;
                                    g0Var4 = g0Var5;
                                } else {
                                    v90Var3 = v90VarD;
                                    da0Var4 = da0Var2;
                                    function33 = function3D;
                                    qaVar3 = qaVarW;
                                    g0Var4 = g0Var5;
                                    function25 = function2T;
                                }
                                i16 = 1788762628;
                            } else {
                                h0VarA0.E();
                                if ((i11 & 16) != 0) {
                                    i12 &= -57345;
                                }
                                if ((i11 & 32) != 0) {
                                    i12 &= -458753;
                                }
                                v90Var3 = v90VarD;
                                da0Var4 = da0Var2;
                                i16 = 1788762628;
                                function33 = function3D;
                                qaVar3 = qaVarW;
                                g0Var4 = g0Var2;
                                function25 = function2T;
                            }
                            h0VarA0.i0();
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.Q(i16, i12, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:168)");
                            }
                            float fV = aa0.f20216a.v();
                            int i20 = (i12 & 14) | 24576 | (i12 & org.objectweb.asm.w.Y1) | (i12 & 896) | (i12 & 7168);
                            int i21 = i12 << 3;
                            h0Var2 = h0VarA0;
                            y0(function23, g0Var4, function25, function33, fV, qaVar3, v90Var3, da0Var4, h0Var2, i20 | (458752 & i21) | (3670016 & i21) | (i21 & 29360128), 0);
                            if (androidx.compose.runtime.j0.G()) {
                                androidx.compose.runtime.j0.P();
                            }
                            g0Var3 = g0Var4;
                            function24 = function25;
                            function32 = function33;
                            qaVar2 = qaVar3;
                            v90Var2 = v90Var3;
                            da0Var3 = da0Var4;
                        } else {
                            h0Var2 = h0VarA0;
                            h0Var2.E();
                            g0Var3 = g0Var2;
                            function24 = function2T;
                            function32 = function3D;
                            qaVar2 = qaVarW;
                            v90Var2 = v90VarD;
                            da0Var3 = da0Var2;
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                            ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.g1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return p1.x0(function2, g0Var3, function24, function32, qaVar2, v90Var2, da0Var3, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                }
                            });
                            return;
                        }
                        return;
                    }
                    i12 |= 1572864;
                    da0Var2 = da0Var;
                    if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function3D = function3;
                if ((i10 & 24576) != 0) {
                }
                if ((196608 & i10) != 0) {
                }
                i15 = i11 & 64;
                if (i15 != 0) {
                }
                da0Var2 = da0Var;
                if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            function2T = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function3D = function3;
            if ((i10 & 24576) != 0) {
            }
            if ((196608 & i10) != 0) {
            }
            i15 = i11 & 64;
            if (i15 != 0) {
            }
            da0Var2 = da0Var;
            if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function2T = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function3D = function3;
        if ((i10 & 24576) != 0) {
        }
        if ((196608 & i10) != 0) {
        }
        i15 = i11 & 64;
        if (i15 != 0) {
        }
        da0Var2 = da0Var;
        if (h0VarA0.r((599187 & i12) != 599186, i12 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit x0(Function2 function2, androidx.compose.ui.g0 g0Var, Function2 function22, Function3 function3, androidx.compose.foundation.layout.qa qaVar, v90 v90Var, da0 da0Var, int i10, int i11, androidx.compose.runtime.h0 h0Var, int i12) {
        w0(function2, g0Var, function22, function3, qaVar, v90Var, da0Var, h0Var, androidx.compose.runtime.n6.a(i10 | 1), i11);
        return Unit.f107790a;
    }

    /* JADX WARN: Removed duplicated region for block: B:143:0x021b  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x022e  */
    /* JADX WARN: Removed duplicated region for block: B:148:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0106  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void y0(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m v90 v90Var, @qd.m da0 da0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23;
        int i12;
        androidx.compose.ui.g0 g0Var2;
        int i13;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2C;
        int i14;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3D;
        int i15;
        float fV;
        androidx.compose.foundation.layout.qa qaVarW;
        v90 v90VarD;
        int i16;
        int i17;
        int i18;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final float f11;
        final androidx.compose.foundation.layout.qa qaVar2;
        final v90 v90Var2;
        final da0 da0Var2;
        androidx.compose.runtime.o7 o7VarC0;
        int i19;
        da0 da0Var3;
        androidx.compose.ui.g0 g0Var4;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        float f12;
        androidx.compose.foundation.layout.qa qaVar3;
        v90 v90Var3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1784421840);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function23 = function2;
        } else {
            function23 = function2;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function23) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        int i20 = i11 & 2;
        if (i20 != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                g0Var2 = g0Var;
                i12 |= h0VarA0.M(g0Var2) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    function2C = function22;
                    i12 |= h0VarA0.t0(function2C) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function3D = function3;
                        i12 |= h0VarA0.t0(function3D) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 == 0) {
                        i12 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            fV = f10;
                            i12 |= h0VarA0.R(fV) ? 16384 : 8192;
                        }
                        if ((196608 & i10) == 0) {
                            if ((i11 & 32) == 0) {
                                qaVarW = qaVar;
                                int i21 = h0VarA0.M(qaVarW) ? 131072 : 65536;
                                i12 |= i21;
                            } else {
                                qaVarW = qaVar;
                            }
                            i12 |= i21;
                        } else {
                            qaVarW = qaVar;
                        }
                        if ((1572864 & i10) == 0) {
                            if ((i11 & 64) == 0) {
                                v90VarD = v90Var;
                                int i22 = h0VarA0.M(v90VarD) ? 1048576 : 524288;
                                i12 |= i22;
                            } else {
                                v90VarD = v90Var;
                            }
                            i12 |= i22;
                        } else {
                            v90VarD = v90Var;
                        }
                        i16 = i11 & 128;
                        if (i16 == 0) {
                            if ((i10 & 12582912) == 0) {
                                i17 = i16;
                                i12 |= h0VarA0.M(da0Var) ? 8388608 : 4194304;
                            }
                            i18 = i12;
                            if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
                                h0Var2 = h0VarA0;
                                h0Var2.E();
                                g0Var3 = g0Var2;
                                function24 = function2C;
                                function32 = function3D;
                                f11 = fV;
                                qaVar2 = qaVarW;
                                v90Var2 = v90VarD;
                                da0Var2 = da0Var;
                            } else {
                                h0VarA0.u0();
                                if ((i10 & 1) == 0 || h0VarA0.H()) {
                                    androidx.compose.ui.g0 g0Var5 = i20 != 0 ? androidx.compose.ui.g0.O : g0Var2;
                                    if (i13 != 0) {
                                        function2C = s6.f27009a.C();
                                    }
                                    if (i14 != 0) {
                                        function3D = s6.f27009a.d();
                                    }
                                    if (i15 != 0) {
                                        fV = aa0.f20216a.v();
                                    }
                                    if ((i11 & 32) != 0) {
                                        i19 = i18 & (-458753);
                                        qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                    } else {
                                        i19 = i18;
                                    }
                                    if ((i11 & 64) != 0) {
                                        i19 &= -3670017;
                                        v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                    }
                                    if (i17 != 0) {
                                        g0Var4 = g0Var5;
                                        da0Var3 = null;
                                    } else {
                                        da0Var3 = da0Var;
                                        g0Var4 = g0Var5;
                                    }
                                    function25 = function2C;
                                    function33 = function3D;
                                    f12 = fV;
                                    qaVar3 = qaVarW;
                                    v90Var3 = v90VarD;
                                } else {
                                    h0VarA0.E();
                                    int i23 = (i11 & 32) != 0 ? i18 & (-458753) : i18;
                                    if ((i11 & 64) != 0) {
                                        i23 &= -3670017;
                                    }
                                    da0Var3 = da0Var;
                                    g0Var4 = g0Var2;
                                    function25 = function2C;
                                    function33 = function3D;
                                    qaVar3 = qaVarW;
                                    v90Var3 = v90VarD;
                                    i19 = i23;
                                    f12 = fV;
                                }
                                h0VarA0.i0();
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.Q(1784421840, i19, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:225)");
                                }
                                androidx.compose.ui.text.v4 v4VarE = ma0.e(c0.e.f67012a.c(), h0VarA0, 6);
                                androidx.compose.ui.text.v4.f37127d.getClass();
                                androidx.compose.ui.text.v4 v4Var = androidx.compose.ui.text.v4.f37129f;
                                e.b bVarU = androidx.compose.ui.e.f31990a.u();
                                androidx.compose.ui.unit.i.f37235b.getClass();
                                int i24 = i19 << 12;
                                h0Var2 = h0VarA0;
                                u0(g0Var4, function23, v4VarE, null, v4Var, bVarU, function25, function33, (androidx.compose.ui.unit.i.l(f12, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(f12, androidx.compose.ui.unit.i.f37237d)) ? aa0.f20216a.v() : f12, qaVar3, v90Var3, da0Var3, h0Var2, ((i19 >> 3) & 14) | 224256 | ((i19 << 3) & org.objectweb.asm.w.Y1) | (3670016 & i24) | (29360128 & i24) | (i24 & androidx.media3.common.z.J), (i19 >> 18) & 126, 0);
                                if (androidx.compose.runtime.j0.G()) {
                                    androidx.compose.runtime.j0.P();
                                }
                                f11 = f12;
                                g0Var3 = g0Var4;
                                function24 = function25;
                                function32 = function33;
                                qaVar2 = qaVar3;
                                v90Var2 = v90Var3;
                                da0Var2 = da0Var3;
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 == null) {
                                ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.n0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return p1.G0(function2, g0Var3, function24, function32, f11, qaVar2, v90Var2, da0Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                    }
                                });
                                return;
                            }
                            return;
                        }
                        i12 |= 12582912;
                        i17 = i16;
                        i18 = i12;
                        if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 == null) {
                        }
                    }
                    fV = f10;
                    if ((196608 & i10) == 0) {
                    }
                    if ((1572864 & i10) == 0) {
                    }
                    i16 = i11 & 128;
                    if (i16 == 0) {
                    }
                    i17 = i16;
                    i18 = i12;
                    if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 == null) {
                    }
                }
                function3D = function3;
                i15 = i11 & 16;
                if (i15 == 0) {
                }
                fV = f10;
                if ((196608 & i10) == 0) {
                }
                if ((1572864 & i10) == 0) {
                }
                i16 = i11 & 128;
                if (i16 == 0) {
                }
                i17 = i16;
                i18 = i12;
                if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 == null) {
                }
            }
            function2C = function22;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function3D = function3;
            i15 = i11 & 16;
            if (i15 == 0) {
            }
            fV = f10;
            if ((196608 & i10) == 0) {
            }
            if ((1572864 & i10) == 0) {
            }
            i16 = i11 & 128;
            if (i16 == 0) {
            }
            i17 = i16;
            i18 = i12;
            if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 == null) {
            }
        }
        g0Var2 = g0Var;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        function2C = function22;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function3D = function3;
        i15 = i11 & 16;
        if (i15 == 0) {
        }
        fV = f10;
        if ((196608 & i10) == 0) {
        }
        if ((1572864 & i10) == 0) {
        }
        i16 = i11 & 128;
        if (i16 == 0) {
        }
        i17 = i16;
        i18 = i12;
        if (h0VarA0.r((i12 & 4793491) == 4793490, i18 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 == null) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0137  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0287  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d3  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0107  */
    @androidx.compose.runtime.q
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void z0(@qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2, @qd.l final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function22, @qd.m androidx.compose.ui.g0 g0Var, @qd.m Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function23, @qd.m Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3, @qd.m e.b bVar, float f10, @qd.m androidx.compose.foundation.layout.qa qaVar, @qd.m v90 v90Var, @qd.m da0 da0Var, @qd.m androidx.compose.runtime.h0 h0Var, final int i10, final int i11) {
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function24;
        int i12;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function25;
        int i13;
        androidx.compose.ui.g0 g0Var2;
        int i14;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function2B;
        int i15;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function3F;
        int i16;
        e.b bVarU;
        int i17;
        int i18;
        int i19;
        int i20;
        androidx.compose.runtime.h0 h0Var2;
        final androidx.compose.foundation.layout.qa qaVar2;
        final da0 da0Var2;
        final androidx.compose.ui.g0 g0Var3;
        final Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function26;
        final Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function32;
        final e.b bVar2;
        final float f11;
        final v90 v90Var2;
        androidx.compose.runtime.o7 o7VarC0;
        float fV;
        androidx.compose.foundation.layout.qa qaVarW;
        int i21;
        v90 v90VarD;
        da0 da0Var3;
        androidx.compose.foundation.layout.qa qaVar3;
        Function2<? super androidx.compose.runtime.h0, ? super Integer, Unit> function27;
        v90 v90Var3;
        Function3<? super androidx.compose.foundation.layout.f9, ? super androidx.compose.runtime.h0, ? super Integer, Unit> function33;
        e.b bVar3;
        androidx.compose.runtime.h0 h0VarA0 = h0Var.a0(1954772493);
        if ((i11 & 1) != 0) {
            i12 = i10 | 6;
            function24 = function2;
        } else {
            function24 = function2;
            if ((i10 & 6) == 0) {
                i12 = (h0VarA0.t0(function24) ? 4 : 2) | i10;
            } else {
                i12 = i10;
            }
        }
        if ((i11 & 2) != 0) {
            i12 |= 48;
        } else {
            if ((i10 & 48) == 0) {
                function25 = function22;
                i12 |= h0VarA0.t0(function25) ? 32 : 16;
            }
            i13 = i11 & 4;
            if (i13 == 0) {
                i12 |= androidx.media3.exoplayer.i5.R0;
            } else {
                if ((i10 & androidx.media3.exoplayer.i5.R0) == 0) {
                    g0Var2 = g0Var;
                    i12 |= h0VarA0.M(g0Var2) ? 256 : 128;
                }
                i14 = i11 & 8;
                if (i14 != 0) {
                    i12 |= 3072;
                } else {
                    if ((i10 & 3072) == 0) {
                        function2B = function23;
                        i12 |= h0VarA0.t0(function2B) ? 2048 : 1024;
                    }
                    i15 = i11 & 16;
                    if (i15 == 0) {
                        i12 |= 24576;
                    } else {
                        if ((i10 & 24576) == 0) {
                            function3F = function3;
                            i12 |= h0VarA0.t0(function3F) ? 16384 : 8192;
                        }
                        i16 = i11 & 32;
                        if (i16 != 0) {
                            i12 |= n.c.f61245m;
                        } else {
                            if ((196608 & i10) == 0) {
                                bVarU = bVar;
                                i12 |= h0VarA0.M(bVarU) ? 131072 : 65536;
                            }
                            i17 = i11 & 64;
                            if (i17 == 0) {
                                i12 |= 1572864;
                            } else if ((i10 & 1572864) == 0) {
                                i12 |= h0VarA0.R(f10) ? 1048576 : 524288;
                            }
                            if ((i10 & 12582912) == 0) {
                                i12 |= ((i11 & 128) == 0 && h0VarA0.M(qaVar)) ? 8388608 : 4194304;
                            }
                            if ((i10 & 100663296) == 0) {
                                i12 |= ((i11 & 256) == 0 && h0VarA0.M(v90Var)) ? 67108864 : androidx.compose.runtime.composer.linkbuffer.f.f30044c;
                            }
                            i18 = i11 & 512;
                            if (i18 != 0) {
                                if ((i10 & 805306368) == 0) {
                                    i19 = i18;
                                    i12 |= h0VarA0.M(da0Var) ? 536870912 : 268435456;
                                }
                                i20 = i12;
                                if (h0VarA0.r((i12 & 306783379) != 306783378, i20 & 1)) {
                                    h0VarA0.u0();
                                    if ((i10 & 1) == 0 || h0VarA0.H()) {
                                        if (i13 != 0) {
                                            g0Var2 = androidx.compose.ui.g0.O;
                                        }
                                        if (i14 != 0) {
                                            function2B = s6.f27009a.b();
                                        }
                                        if (i15 != 0) {
                                            function3F = s6.f27009a.f();
                                        }
                                        if (i16 != 0) {
                                            bVarU = androidx.compose.ui.e.f31990a.u();
                                        }
                                        fV = i17 != 0 ? aa0.f20216a.v() : f10;
                                        if ((i11 & 128) != 0) {
                                            qaVarW = aa0.f20216a.w(h0VarA0, 6);
                                            i21 = i20 & (-29360129);
                                        } else {
                                            qaVarW = qaVar;
                                            i21 = i20;
                                        }
                                        if ((i11 & 256) != 0) {
                                            v90VarD = aa0.f20216a.D(h0VarA0, 6);
                                            i21 &= -234881025;
                                        } else {
                                            v90VarD = v90Var;
                                        }
                                        if (i19 != 0) {
                                            qaVar3 = qaVarW;
                                            function27 = function2B;
                                            v90Var3 = v90VarD;
                                            function33 = function3F;
                                            da0Var3 = null;
                                        } else {
                                            da0Var3 = da0Var;
                                            qaVar3 = qaVarW;
                                            function27 = function2B;
                                            v90Var3 = v90VarD;
                                            function33 = function3F;
                                        }
                                        bVar3 = bVarU;
                                    } else {
                                        h0VarA0.E();
                                        int i22 = (i11 & 128) != 0 ? i20 & (-29360129) : i20;
                                        if ((i11 & 256) != 0) {
                                            i22 &= -234881025;
                                        }
                                        qaVar3 = qaVar;
                                        v90Var3 = v90Var;
                                        da0Var3 = da0Var;
                                        i21 = i22;
                                        function27 = function2B;
                                        function33 = function3F;
                                        bVar3 = bVarU;
                                        fV = f10;
                                    }
                                    androidx.compose.ui.g0 g0Var4 = g0Var2;
                                    h0VarA0.i0();
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.Q(1954772493, i21, -1, "androidx.compose.material3.TopAppBar (AppBar.kt:383)");
                                    }
                                    c0.e eVar = c0.e.f67012a;
                                    androidx.compose.ui.text.v4 v4VarE = ma0.e(eVar.c(), h0VarA0, 6);
                                    androidx.compose.ui.text.v4 v4VarE2 = ma0.e(eVar.b(), h0VarA0, 6);
                                    androidx.compose.ui.unit.i.f37235b.getClass();
                                    int i23 = i21 << 6;
                                    int i24 = i21 << 9;
                                    h0Var2 = h0VarA0;
                                    u0(g0Var4, function24, v4VarE, function25, v4VarE2, bVar3, function27, function33, (androidx.compose.ui.unit.i.l(fV, androidx.compose.ui.unit.i.f37238e) || androidx.compose.ui.unit.i.l(fV, androidx.compose.ui.unit.i.f37237d)) ? aa0.f20216a.v() : fV, qaVar3, v90Var3, da0Var3, h0Var2, ((i21 >> 6) & 14) | ((i21 << 3) & org.objectweb.asm.w.Y1) | (i23 & 7168) | (458752 & i21) | (3670016 & i24) | (i24 & 29360128) | (i23 & androidx.media3.common.z.J), (i21 >> 24) & 126, 0);
                                    if (androidx.compose.runtime.j0.G()) {
                                        androidx.compose.runtime.j0.P();
                                    }
                                    f11 = fV;
                                    g0Var3 = g0Var4;
                                    bVar2 = bVar3;
                                    function26 = function27;
                                    function32 = function33;
                                    qaVar2 = qaVar3;
                                    v90Var2 = v90Var3;
                                    da0Var2 = da0Var3;
                                } else {
                                    h0Var2 = h0VarA0;
                                    h0Var2.E();
                                    qaVar2 = qaVar;
                                    da0Var2 = da0Var;
                                    g0Var3 = g0Var2;
                                    function26 = function2B;
                                    function32 = function3F;
                                    bVar2 = bVarU;
                                    f11 = f10;
                                    v90Var2 = v90Var;
                                }
                                o7VarC0 = h0Var2.c0();
                                if (o7VarC0 != null) {
                                    ((androidx.compose.runtime.m6) o7VarC0).a(new Function2() { // from class: androidx.compose.material3.l0
                                        @Override // kotlin.jvm.functions.Function2
                                        public final Object invoke(Object obj, Object obj2) {
                                            return p1.H0(function2, function22, g0Var3, function26, function32, bVar2, f11, qaVar2, v90Var2, da0Var2, i10, i11, (androidx.compose.runtime.h0) obj, ((Integer) obj2).intValue());
                                        }
                                    });
                                    return;
                                }
                                return;
                            }
                            i12 |= 805306368;
                            i19 = i18;
                            i20 = i12;
                            if (h0VarA0.r((i12 & 306783379) != 306783378, i20 & 1)) {
                            }
                            o7VarC0 = h0Var2.c0();
                            if (o7VarC0 != null) {
                            }
                        }
                        bVarU = bVar;
                        i17 = i11 & 64;
                        if (i17 == 0) {
                        }
                        if ((i10 & 12582912) == 0) {
                        }
                        if ((i10 & 100663296) == 0) {
                        }
                        i18 = i11 & 512;
                        if (i18 != 0) {
                        }
                        i19 = i18;
                        i20 = i12;
                        if (h0VarA0.r((i12 & 306783379) != 306783378, i20 & 1)) {
                        }
                        o7VarC0 = h0Var2.c0();
                        if (o7VarC0 != null) {
                        }
                    }
                    function3F = function3;
                    i16 = i11 & 32;
                    if (i16 != 0) {
                    }
                    bVarU = bVar;
                    i17 = i11 & 64;
                    if (i17 == 0) {
                    }
                    if ((i10 & 12582912) == 0) {
                    }
                    if ((i10 & 100663296) == 0) {
                    }
                    i18 = i11 & 512;
                    if (i18 != 0) {
                    }
                    i19 = i18;
                    i20 = i12;
                    if (h0VarA0.r((i12 & 306783379) != 306783378, i20 & 1)) {
                    }
                    o7VarC0 = h0Var2.c0();
                    if (o7VarC0 != null) {
                    }
                }
                function2B = function23;
                i15 = i11 & 16;
                if (i15 == 0) {
                }
                function3F = function3;
                i16 = i11 & 32;
                if (i16 != 0) {
                }
                bVarU = bVar;
                i17 = i11 & 64;
                if (i17 == 0) {
                }
                if ((i10 & 12582912) == 0) {
                }
                if ((i10 & 100663296) == 0) {
                }
                i18 = i11 & 512;
                if (i18 != 0) {
                }
                i19 = i18;
                i20 = i12;
                if (h0VarA0.r((i12 & 306783379) != 306783378, i20 & 1)) {
                }
                o7VarC0 = h0Var2.c0();
                if (o7VarC0 != null) {
                }
            }
            g0Var2 = g0Var;
            i14 = i11 & 8;
            if (i14 != 0) {
            }
            function2B = function23;
            i15 = i11 & 16;
            if (i15 == 0) {
            }
            function3F = function3;
            i16 = i11 & 32;
            if (i16 != 0) {
            }
            bVarU = bVar;
            i17 = i11 & 64;
            if (i17 == 0) {
            }
            if ((i10 & 12582912) == 0) {
            }
            if ((i10 & 100663296) == 0) {
            }
            i18 = i11 & 512;
            if (i18 != 0) {
            }
            i19 = i18;
            i20 = i12;
            if (h0VarA0.r((i12 & 306783379) != 306783378, i20 & 1)) {
            }
            o7VarC0 = h0Var2.c0();
            if (o7VarC0 != null) {
            }
        }
        function25 = function22;
        i13 = i11 & 4;
        if (i13 == 0) {
        }
        g0Var2 = g0Var;
        i14 = i11 & 8;
        if (i14 != 0) {
        }
        function2B = function23;
        i15 = i11 & 16;
        if (i15 == 0) {
        }
        function3F = function3;
        i16 = i11 & 32;
        if (i16 != 0) {
        }
        bVarU = bVar;
        i17 = i11 & 64;
        if (i17 == 0) {
        }
        if ((i10 & 12582912) == 0) {
        }
        if ((i10 & 100663296) == 0) {
        }
        i18 = i11 & 512;
        if (i18 != 0) {
        }
        i19 = i18;
        i20 = i12;
        if (h0VarA0.r((i12 & 306783379) != 306783378, i20 & 1)) {
        }
        o7VarC0 = h0Var2.c0();
        if (o7VarC0 != null) {
        }
    }
}