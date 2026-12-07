package androidx.activity;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.os.Trace;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.Window;
import android.window.OnBackInvokedDispatcher;
import androidx.activity.ComponentActivity;
import androidx.activity.result.IntentSenderRequest;
import androidx.lifecycle.d0;
import androidx.lifecycle.k2;
import androidx.lifecycle.n2;
import androidx.lifecycle.o2;
import androidx.lifecycle.q2;
import androidx.lifecycle.s2;
import androidx.savedstate.j;
import b.a;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: ComponentActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0090\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\b\u0016\u0018\u0000 é\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u00042\u00020\u00052\u00020\u00062\u00020\u00072\u00020\b2\u00020\t2\u00020\n2\u00020\u000b2\u00020\f2\u00020\r2\u00020\u000e2\u00020\u000f2\u00020\u00102\u00020\u00112\u00020\u0012:\bê\u0001ë\u0001ì\u0001í\u0001B\u0007¢\u0006\u0004\b\u0013\u0010\u0014B\u0013\b\u0017\u0012\b\b\u0001\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0013\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u0019\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010#\u001a\u00020\u00182\b\u0010\"\u001a\u0004\u0018\u00010!H\u0014¢\u0006\u0004\b#\u0010$J\u0017\u0010&\u001a\u00020\u00182\u0006\u0010%\u001a\u00020!H\u0015¢\u0006\u0004\b&\u0010$J\u000f\u0010(\u001a\u0004\u0018\u00010'¢\u0006\u0004\b(\u0010)J\u0011\u0010*\u001a\u0004\u0018\u00010'H\u0017¢\u0006\u0004\b*\u0010)J\u0019\u0010,\u001a\u00020\u00182\b\b\u0001\u0010+\u001a\u00020\u0015H\u0016¢\u0006\u0004\b,\u0010\u0017J\u0019\u0010,\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010-H\u0016¢\u0006\u0004\b,\u0010/J#\u0010,\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b,\u00102J#\u00103\u001a\u00020\u00182\b\u0010.\u001a\u0004\u0018\u00010-2\b\u00101\u001a\u0004\u0018\u000100H\u0016¢\u0006\u0004\b3\u00102J\u000f\u00104\u001a\u00020\u0018H\u0017¢\u0006\u0004\b4\u0010\u0014J\u0011\u00106\u001a\u0004\u0018\u000105H\u0016¢\u0006\u0004\b6\u00107J\u0015\u0010:\u001a\u00020\u00182\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;J\u0015\u0010<\u001a\u00020\u00182\u0006\u00109\u001a\u000208¢\u0006\u0004\b<\u0010;J)\u0010A\u001a\u00020@2\u0006\u0010=\u001a\u00020\u00152\b\u0010.\u001a\u0004\u0018\u00010-2\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bA\u0010BJ\u001f\u0010C\u001a\u00020@2\u0006\u0010=\u001a\u00020\u00152\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bC\u0010DJ\u001f\u0010G\u001a\u00020@2\u0006\u0010=\u001a\u00020\u00152\u0006\u0010F\u001a\u00020EH\u0016¢\u0006\u0004\bG\u0010HJ\u001f\u0010I\u001a\u00020\u00182\u0006\u0010=\u001a\u00020\u00152\u0006\u0010?\u001a\u00020>H\u0016¢\u0006\u0004\bI\u0010JJ\u0017\u0010M\u001a\u00020\u00182\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bM\u0010NJ\u001f\u0010M\u001a\u00020\u00182\u0006\u0010L\u001a\u00020K2\u0006\u0010O\u001a\u00020\u0003H\u0016¢\u0006\u0004\bM\u0010PJ'\u0010M\u001a\u00020\u00182\u0006\u0010L\u001a\u00020K2\u0006\u0010O\u001a\u00020\u00032\u0006\u0010R\u001a\u00020QH\u0017¢\u0006\u0004\bM\u0010SJ\u0017\u0010T\u001a\u00020\u00182\u0006\u0010L\u001a\u00020KH\u0016¢\u0006\u0004\bT\u0010NJ\u000f\u0010U\u001a\u00020\u0018H\u0016¢\u0006\u0004\bU\u0010\u0014J\u000f\u0010V\u001a\u00020\u0018H\u0017¢\u0006\u0004\bV\u0010\u0014J\u001f\u0010Z\u001a\u00020\u00182\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u0015H\u0017¢\u0006\u0004\bZ\u0010[J)\u0010Z\u001a\u00020\u00182\u0006\u0010X\u001a\u00020W2\u0006\u0010Y\u001a\u00020\u00152\b\u0010\\\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bZ\u0010]JA\u0010c\u001a\u00020\u00182\u0006\u0010X\u001a\u00020^2\u0006\u0010Y\u001a\u00020\u00152\b\u0010_\u001a\u0004\u0018\u00010W2\u0006\u0010`\u001a\u00020\u00152\u0006\u0010a\u001a\u00020\u00152\u0006\u0010b\u001a\u00020\u0015H\u0017¢\u0006\u0004\bc\u0010dJK\u0010c\u001a\u00020\u00182\u0006\u0010X\u001a\u00020^2\u0006\u0010Y\u001a\u00020\u00152\b\u0010_\u001a\u0004\u0018\u00010W2\u0006\u0010`\u001a\u00020\u00152\u0006\u0010a\u001a\u00020\u00152\u0006\u0010b\u001a\u00020\u00152\b\u0010\\\u001a\u0004\u0018\u00010!H\u0017¢\u0006\u0004\bc\u0010eJ)\u0010h\u001a\u00020\u00182\u0006\u0010Y\u001a\u00020\u00152\u0006\u0010f\u001a\u00020\u00152\b\u0010g\u001a\u0004\u0018\u00010WH\u0015¢\u0006\u0004\bh\u0010iJ-\u0010o\u001a\u00020\u00182\u0006\u0010Y\u001a\u00020\u00152\f\u0010l\u001a\b\u0012\u0004\u0012\u00020k0j2\u0006\u0010n\u001a\u00020mH\u0017¢\u0006\u0004\bo\u0010pJI\u0010z\u001a\b\u0012\u0004\u0012\u00028\u00000y\"\u0004\b\u0000\u0010q\"\u0004\b\u0001\u0010r2\u0012\u0010t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010s2\u0006\u0010v\u001a\u00020u2\f\u0010x\u001a\b\u0012\u0004\u0012\u00028\u00010w¢\u0006\u0004\bz\u0010{JA\u0010z\u001a\b\u0012\u0004\u0012\u00028\u00000y\"\u0004\b\u0000\u0010q\"\u0004\b\u0001\u0010r2\u0012\u0010t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010s2\f\u0010x\u001a\b\u0012\u0004\u0012\u00028\u00010w¢\u0006\u0004\bz\u0010|J\u0018\u0010\u007f\u001a\u00020\u00182\u0006\u0010~\u001a\u00020}H\u0017¢\u0006\u0005\b\u007f\u0010\u0080\u0001J\u001f\u0010\u0082\u0001\u001a\u00020\u00182\r\u00109\u001a\t\u0012\u0004\u0012\u00020}0\u0081\u0001¢\u0006\u0006\b\u0082\u0001\u0010\u0083\u0001J\u001f\u0010\u0084\u0001\u001a\u00020\u00182\r\u00109\u001a\t\u0012\u0004\u0012\u00020}0\u0081\u0001¢\u0006\u0006\b\u0084\u0001\u0010\u0083\u0001J\u001a\u0010\u0086\u0001\u001a\u00020\u00182\u0007\u0010\u0085\u0001\u001a\u00020\u0015H\u0017¢\u0006\u0005\b\u0086\u0001\u0010\u0017J\u001f\u0010\u0087\u0001\u001a\u00020\u00182\r\u00109\u001a\t\u0012\u0004\u0012\u00020\u00150\u0081\u0001¢\u0006\u0006\b\u0087\u0001\u0010\u0083\u0001J\u001f\u0010\u0088\u0001\u001a\u00020\u00182\r\u00109\u001a\t\u0012\u0004\u0012\u00020\u00150\u0081\u0001¢\u0006\u0006\b\u0088\u0001\u0010\u0083\u0001J\u001a\u0010\u0089\u0001\u001a\u00020\u00182\u0006\u0010X\u001a\u00020WH\u0015¢\u0006\u0006\b\u0089\u0001\u0010\u008a\u0001J\u001f\u0010\u008b\u0001\u001a\u00020\u00182\r\u00109\u001a\t\u0012\u0004\u0012\u00020W0\u0081\u0001¢\u0006\u0006\b\u008b\u0001\u0010\u0083\u0001J\u001f\u0010\u008c\u0001\u001a\u00020\u00182\r\u00109\u001a\t\u0012\u0004\u0012\u00020W0\u0081\u0001¢\u0006\u0006\b\u008c\u0001\u0010\u0083\u0001J\u001b\u0010\u008e\u0001\u001a\u00020\u00182\u0007\u0010\u008d\u0001\u001a\u00020@H\u0017¢\u0006\u0006\b\u008e\u0001\u0010\u008f\u0001J#\u0010\u008e\u0001\u001a\u00020\u00182\u0007\u0010\u008d\u0001\u001a\u00020@2\u0006\u0010~\u001a\u00020}H\u0017¢\u0006\u0006\b\u008e\u0001\u0010\u0090\u0001J \u0010\u0092\u0001\u001a\u00020\u00182\u000e\u00109\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010\u0081\u0001¢\u0006\u0006\b\u0092\u0001\u0010\u0083\u0001J \u0010\u0093\u0001\u001a\u00020\u00182\u000e\u00109\u001a\n\u0012\u0005\u0012\u00030\u0091\u00010\u0081\u0001¢\u0006\u0006\b\u0093\u0001\u0010\u0083\u0001J\u001b\u0010\u0095\u0001\u001a\u00020\u00182\u0007\u0010\u0094\u0001\u001a\u00020@H\u0017¢\u0006\u0006\b\u0095\u0001\u0010\u008f\u0001J#\u0010\u0095\u0001\u001a\u00020\u00182\u0007\u0010\u0094\u0001\u001a\u00020@2\u0006\u0010~\u001a\u00020}H\u0017¢\u0006\u0006\b\u0095\u0001\u0010\u0090\u0001J \u0010\u0097\u0001\u001a\u00020\u00182\u000e\u00109\u001a\n\u0012\u0005\u0012\u00030\u0096\u00010\u0081\u0001¢\u0006\u0006\b\u0097\u0001\u0010\u0083\u0001J \u0010\u0098\u0001\u001a\u00020\u00182\u000e\u00109\u001a\n\u0012\u0005\u0012\u00030\u0096\u00010\u0081\u0001¢\u0006\u0006\b\u0098\u0001\u0010\u0083\u0001J\u0011\u0010\u0099\u0001\u001a\u00020\u0018H\u0015¢\u0006\u0005\b\u0099\u0001\u0010\u0014J\u0019\u0010\u009b\u0001\u001a\u00020\u00182\u0007\u00109\u001a\u00030\u009a\u0001¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0019\u0010\u009d\u0001\u001a\u00020\u00182\u0007\u00109\u001a\u00030\u009a\u0001¢\u0006\u0006\b\u009d\u0001\u0010\u009c\u0001J\u0011\u0010\u009e\u0001\u001a\u00020\u0018H\u0016¢\u0006\u0005\b\u009e\u0001\u0010\u0014R\u0018\u0010 \u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001R\u0018\u0010£\u0001\u001a\u00030¢\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b£\u0001\u0010¤\u0001R\u001f\u0010¦\u0001\u001a\u00030¥\u00018\u0002X\u0082\u0004¢\u0006\u000f\n\u0006\b¦\u0001\u0010§\u0001\u0012\u0005\b¨\u0001\u0010\u0014R\u001c\u0010ª\u0001\u001a\u0005\u0018\u00010©\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bª\u0001\u0010«\u0001R\u0017\u0010¬\u0001\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¬\u0001\u0010\u00ad\u0001R!\u0010³\u0001\u001a\u00030®\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\b¯\u0001\u0010°\u0001\u001a\u0006\b±\u0001\u0010²\u0001R\u0016\u0010\u0016\u001a\u00020\u00158\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010qR\u0018\u0010µ\u0001\u001a\u00030´\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bµ\u0001\u0010¶\u0001R\u001c\u0010·\u0001\u001a\u00020u8\u0006¢\u0006\u0010\n\u0006\b·\u0001\u0010¸\u0001\u001a\u0006\b¹\u0001\u0010º\u0001R%\u0010¼\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020}0\u0081\u00010»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¼\u0001\u0010½\u0001R%\u0010¾\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u00150\u0081\u00010»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¾\u0001\u0010½\u0001R%\u0010¿\u0001\u001a\u0010\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020W0\u0081\u00010»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b¿\u0001\u0010½\u0001R&\u0010À\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0091\u00010\u0081\u00010»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÀ\u0001\u0010½\u0001R&\u0010Á\u0001\u001a\u0011\u0012\f\u0012\n\u0012\u0005\u0012\u00030\u0096\u00010\u0081\u00010»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÁ\u0001\u0010½\u0001R\u001f\u0010Â\u0001\u001a\n\u0012\u0005\u0012\u00030\u009a\u00010»\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\bÂ\u0001\u0010½\u0001R\u0019\u0010Ã\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÃ\u0001\u0010Ä\u0001R\u0019\u0010Å\u0001\u001a\u00020@8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÅ\u0001\u0010Ä\u0001R!\u0010Ê\u0001\u001a\u00030Æ\u00018BX\u0082\u0084\u0002¢\u0006\u0010\n\u0006\bÇ\u0001\u0010°\u0001\u001a\u0006\bÈ\u0001\u0010É\u0001R!\u0010Ï\u0001\u001a\u00030Ë\u00018VX\u0096\u0084\u0002¢\u0006\u0010\n\u0006\bÌ\u0001\u0010°\u0001\u001a\u0006\bÍ\u0001\u0010Î\u0001R \u0010Ó\u0001\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\u0010\n\u0006\bÐ\u0001\u0010°\u0001\u001a\u0006\bÑ\u0001\u0010Ò\u0001R\u0018\u0010Õ\u0001\u001a\u0004\u0018\u00010'8WX\u0096\u0004¢\u0006\u0007\u001a\u0005\bÔ\u0001\u0010)R\u0018\u0010Ù\u0001\u001a\u00030Ö\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\b×\u0001\u0010Ø\u0001R\u0018\u0010Ü\u0001\u001a\u00030©\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bÚ\u0001\u0010Û\u0001R\u0018\u0010à\u0001\u001a\u00030Ý\u00018WX\u0096\u0004¢\u0006\b\u001a\u0006\bÞ\u0001\u0010ß\u0001R\u0018\u0010ä\u0001\u001a\u00030á\u00018VX\u0096\u0004¢\u0006\b\u001a\u0006\bâ\u0001\u0010ã\u0001R\u0015\u0010è\u0001\u001a\u00030å\u00018F¢\u0006\b\u001a\u0006\bæ\u0001\u0010ç\u0001¨\u0006î\u0001"}, d2 = {"Landroidx/activity/ComponentActivity;", "Landroidx/core/app/ComponentActivity;", "Landroidx/activity/contextaware/a;", "Landroidx/lifecycle/o0;", "Landroidx/lifecycle/o2;", "Landroidx/lifecycle/a0;", "Landroidx/savedstate/m;", "Landroidx/activity/l1;", "Landroidx/navigationevent/d;", "Landroidx/activity/result/n;", "Landroidx/activity/result/b;", "Landroidx/core/content/d0;", "Landroidx/core/content/e0;", "Landroidx/core/app/f0;", "Landroidx/core/app/e0;", "Landroidx/core/app/g0;", "Landroidx/core/app/h0;", "Landroidx/core/view/n0;", "Landroidx/activity/z0;", "<init>", "()V", "", "contentLayoutId", "(I)V", "", "ensureViewModelStore", "Landroidx/activity/j1;", "dispatcher", "addObserverForBackInvoker", "(Landroidx/activity/j1;)V", "Landroidx/activity/ComponentActivity$d;", "createFullyDrawnExecutor", "()Landroidx/activity/ComponentActivity$d;", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "outState", "onSaveInstanceState", "", "onRetainNonConfigurationInstance", "()Ljava/lang/Object;", "onRetainCustomNonConfigurationInstance", "layoutResID", "setContentView", "Landroid/view/View;", "view", "(Landroid/view/View;)V", "Landroid/view/ViewGroup$LayoutParams;", "params", "(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V", "addContentView", "initializeViewTreeOwners", "Landroid/content/Context;", "peekAvailableContext", "()Landroid/content/Context;", "Landroidx/activity/contextaware/d;", "listener", "addOnContextAvailableListener", "(Landroidx/activity/contextaware/d;)V", "removeOnContextAvailableListener", "featureId", "Landroid/view/Menu;", "menu", "", "onPreparePanel", "(ILandroid/view/View;Landroid/view/Menu;)Z", "onCreatePanelMenu", "(ILandroid/view/Menu;)Z", "Landroid/view/MenuItem;", "item", "onMenuItemSelected", "(ILandroid/view/MenuItem;)Z", "onPanelClosed", "(ILandroid/view/Menu;)V", "Landroidx/core/view/t0;", "provider", "addMenuProvider", "(Landroidx/core/view/t0;)V", "owner", "(Landroidx/core/view/t0;Landroidx/lifecycle/o0;)V", "Landroidx/lifecycle/d0$b;", "state", "(Landroidx/core/view/t0;Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$b;)V", "removeMenuProvider", "invalidateMenu", "onBackPressed", "Landroid/content/Intent;", "intent", "requestCode", "startActivityForResult", "(Landroid/content/Intent;I)V", "options", "(Landroid/content/Intent;ILandroid/os/Bundle;)V", "Landroid/content/IntentSender;", "fillInIntent", "flagsMask", "flagsValues", "extraFlags", "startIntentSenderForResult", "(Landroid/content/IntentSender;ILandroid/content/Intent;III)V", "(Landroid/content/IntentSender;ILandroid/content/Intent;IIILandroid/os/Bundle;)V", "resultCode", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "", "", "permissions", "", "grantResults", "onRequestPermissionsResult", "(I[Ljava/lang/String;[I)V", "I", "O", "Lb/a;", "contract", "Landroidx/activity/result/m;", "registry", "Landroidx/activity/result/a;", "callback", "Landroidx/activity/result/i;", "registerForActivityResult", "(Lb/a;Landroidx/activity/result/m;Landroidx/activity/result/a;)Landroidx/activity/result/i;", "(Lb/a;Landroidx/activity/result/a;)Landroidx/activity/result/i;", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "Landroidx/core/util/e;", "addOnConfigurationChangedListener", "(Landroidx/core/util/e;)V", "removeOnConfigurationChangedListener", "level", "onTrimMemory", "addOnTrimMemoryListener", "removeOnTrimMemoryListener", "onNewIntent", "(Landroid/content/Intent;)V", "addOnNewIntentListener", "removeOnNewIntentListener", "isInMultiWindowMode", "onMultiWindowModeChanged", "(Z)V", "(ZLandroid/content/res/Configuration;)V", "Landroidx/core/app/s;", "addOnMultiWindowModeChangedListener", "removeOnMultiWindowModeChangedListener", "isInPictureInPictureMode", "onPictureInPictureModeChanged", "Landroidx/core/app/l0;", "addOnPictureInPictureModeChangedListener", "removeOnPictureInPictureModeChangedListener", "onUserLeaveHint", "Ljava/lang/Runnable;", "addOnUserLeaveHintListener", "(Ljava/lang/Runnable;)V", "removeOnUserLeaveHintListener", "reportFullyDrawn", "Landroidx/activity/contextaware/b;", "contextAwareHelper", "Landroidx/activity/contextaware/b;", "Landroidx/core/view/q0;", "menuHostHelper", "Landroidx/core/view/q0;", "Landroidx/savedstate/l;", "savedStateRegistryController", "Landroidx/savedstate/l;", "getSavedStateRegistryController$annotations", "Landroidx/lifecycle/n2;", "_viewModelStore", "Landroidx/lifecycle/n2;", "reportFullyDrawnExecutor", "Landroidx/activity/ComponentActivity$d;", "Landroidx/activity/x0;", "fullyDrawnReporter$delegate", "Lkotlin/Lazy;", "getFullyDrawnReporter", "()Landroidx/activity/x0;", "fullyDrawnReporter", "Ljava/util/concurrent/atomic/AtomicInteger;", "nextLocalRequestCode", "Ljava/util/concurrent/atomic/AtomicInteger;", "activityResultRegistry", "Landroidx/activity/result/m;", "getActivityResultRegistry", "()Landroidx/activity/result/m;", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onConfigurationChangedListeners", "Ljava/util/concurrent/CopyOnWriteArrayList;", "onTrimMemoryListeners", "onNewIntentListeners", "onMultiWindowModeChangedListeners", "onPictureInPictureModeChangedListeners", "onUserLeaveHintListeners", "dispatchingOnMultiWindowModeChanged", "Z", "dispatchingOnPictureInPictureModeChanged", "Landroidx/navigationevent/a;", "onBackPressedInput$delegate", "getOnBackPressedInput", "()Landroidx/navigationevent/a;", "onBackPressedInput", "Landroidx/lifecycle/k2$c;", "defaultViewModelProviderFactory$delegate", "getDefaultViewModelProviderFactory", "()Landroidx/lifecycle/k2$c;", "defaultViewModelProviderFactory", "onBackPressedDispatcher$delegate", "getOnBackPressedDispatcher", "()Landroidx/activity/j1;", "onBackPressedDispatcher", "getLastCustomNonConfigurationInstance", "lastCustomNonConfigurationInstance", "Landroidx/lifecycle/d0;", "getLifecycle", "()Landroidx/lifecycle/d0;", "lifecycle", "getViewModelStore", "()Landroidx/lifecycle/n2;", "viewModelStore", "Lx2/a;", "getDefaultViewModelCreationExtras", "()Lx2/a;", "defaultViewModelCreationExtras", "Landroidx/navigationevent/c;", "getNavigationEventDispatcher", "()Landroidx/navigationevent/c;", "navigationEventDispatcher", "Landroidx/savedstate/j;", "getSavedStateRegistry", "()Landroidx/savedstate/j;", "savedStateRegistry", "Companion", "c", "d", "e", "b", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
public class ComponentActivity extends androidx.core.app.ComponentActivity implements androidx.activity.contextaware.a, androidx.lifecycle.o0, o2, androidx.lifecycle.a0, androidx.savedstate.m, l1, androidx.navigationevent.d, androidx.activity.result.n, androidx.activity.result.b, androidx.core.content.d0, androidx.core.content.e0, androidx.core.app.f0, androidx.core.app.e0, androidx.core.app.g0, androidx.core.app.h0, androidx.core.view.n0, z0 {

    @qd.l
    private static final String ACTIVITY_RESULT_TAG = "android:support:activity-result";

    @qd.l
    private static final b Companion = new b();

    @qd.m
    private n2 _viewModelStore;

    @qd.l
    private final androidx.activity.result.m activityResultRegistry;

    @androidx.annotation.j0
    private int contentLayoutId;

    @qd.l
    private final androidx.activity.contextaware.b contextAwareHelper;

    @qd.l
    private final Lazy defaultViewModelProviderFactory$delegate;
    private boolean dispatchingOnMultiWindowModeChanged;
    private boolean dispatchingOnPictureInPictureModeChanged;

    @qd.l
    private final Lazy fullyDrawnReporter$delegate;

    @qd.l
    private final androidx.core.view.q0 menuHostHelper;

    @qd.l
    private final AtomicInteger nextLocalRequestCode;

    @qd.l
    private final Lazy onBackPressedDispatcher$delegate;

    @qd.l
    private final Lazy onBackPressedInput$delegate;

    @qd.l
    private final CopyOnWriteArrayList<androidx.core.util.e<Configuration>> onConfigurationChangedListeners;

    @qd.l
    private final CopyOnWriteArrayList<androidx.core.util.e<androidx.core.app.s>> onMultiWindowModeChangedListeners;

    @qd.l
    private final CopyOnWriteArrayList<androidx.core.util.e<Intent>> onNewIntentListeners;

    @qd.l
    private final CopyOnWriteArrayList<androidx.core.util.e<androidx.core.app.l0>> onPictureInPictureModeChangedListeners;

    @qd.l
    private final CopyOnWriteArrayList<androidx.core.util.e<Integer>> onTrimMemoryListeners;

    @qd.l
    private final CopyOnWriteArrayList<Runnable> onUserLeaveHintListeners;

    @qd.l
    private final d reportFullyDrawnExecutor;

    @qd.l
    private final androidx.savedstate.l savedStateRegistryController;

    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"androidx/activity/ComponentActivity$a", "Landroidx/lifecycle/j0;", "Landroidx/lifecycle/o0;", "source", "Landroidx/lifecycle/d0$a;", "event", "", "k", "(Landroidx/lifecycle/o0;Landroidx/lifecycle/d0$a;)V", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class a implements androidx.lifecycle.j0 {
        a() {
        }

        @Override // androidx.lifecycle.j0
        public void k(androidx.lifecycle.o0 source, d0.a event) {
            Intrinsics.p(source, "source");
            Intrinsics.p(event, "event");
            ComponentActivity.this.ensureViewModelStore();
            ComponentActivity.this.getLifecycle().g(this);
        }
    }

    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/activity/ComponentActivity$b;", "", "<init>", "()V", "", "ACTIVITY_RESULT_TAG", "Ljava/lang/String;", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private static final class b {
        private b() {
        }

        public b(DefaultConstructorMarker defaultConstructorMarker) {
        }
    }

    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R$\u0010\t\u001a\u0004\u0018\u00010\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0004\u0010\u0006\"\u0004\b\u0007\u0010\bR$\u0010\u0010\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Landroidx/activity/ComponentActivity$c;", "", "<init>", "()V", "a", "Ljava/lang/Object;", "()Ljava/lang/Object;", "c", "(Ljava/lang/Object;)V", "custom", "Landroidx/lifecycle/n2;", "b", "Landroidx/lifecycle/n2;", "()Landroidx/lifecycle/n2;", "d", "(Landroidx/lifecycle/n2;)V", "viewModelStore", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @qd.m
        private Object f1218a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private n2 f1219b;

        @qd.m
        public final Object a() {
            return this.f1218a;
        }

        @qd.m
        public final n2 b() {
            return this.f1219b;
        }

        public final void c(@qd.m Object obj) {
            this.f1218a = obj;
        }

        public final void d(@qd.m n2 n2Var) {
            this.f1219b = n2Var;
        }
    }

    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\bb\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H&¢\u0006\u0004\b\u0007\u0010\bø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\tÀ\u0006\u0001"}, d2 = {"Landroidx/activity/ComponentActivity$d;", "Ljava/util/concurrent/Executor;", "Landroid/view/View;", "view", "", "g1", "(Landroid/view/View;)V", "G2", "()V", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    private interface d extends Executor {
        void G2();

        void g1(@qd.l View view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0082\u0004\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0010\u0010\fJ\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fR\u0017\u0010\u0017\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R$\u0010\u001d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u000fR\"\u0010$\u001a\u00020\u001e8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Landroidx/activity/ComponentActivity$e;", "Landroidx/activity/ComponentActivity$d;", "Landroid/view/ViewTreeObserver$OnDrawListener;", "Ljava/lang/Runnable;", "<init>", "(Landroidx/activity/ComponentActivity;)V", "Landroid/view/View;", "view", "", "g1", "(Landroid/view/View;)V", "G2", "()V", "runnable", "execute", "(Ljava/lang/Runnable;)V", "onDraw", "run", "", "a", "J", "d", "()J", "endWatchTimeMillis", "b", "Ljava/lang/Runnable;", "c", "()Ljava/lang/Runnable;", "f", "currentRunnable", "", "Z", "e", "()Z", "g", "(Z)V", "onDrawScheduled", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    final class e implements d, ViewTreeObserver.OnDrawListener, Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final long f1220a = SystemClock.uptimeMillis() + ((long) 10000);

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @qd.m
        private Runnable f1221b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private boolean f1222c;

        public e() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void b(e eVar) {
            Runnable runnable = eVar.f1221b;
            if (runnable != null) {
                Intrinsics.m(runnable);
                runnable.run();
                eVar.f1221b = null;
            }
        }

        @Override // androidx.activity.ComponentActivity.d
        public void G2() {
            ComponentActivity.this.getWindow().getDecorView().removeCallbacks(this);
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }

        @qd.m
        public final Runnable c() {
            return this.f1221b;
        }

        public final long d() {
            return this.f1220a;
        }

        public final boolean e() {
            return this.f1222c;
        }

        @Override // java.util.concurrent.Executor
        public void execute(@qd.l Runnable runnable) {
            Intrinsics.p(runnable, "runnable");
            this.f1221b = runnable;
            View decorView = ComponentActivity.this.getWindow().getDecorView();
            Intrinsics.o(decorView, "getDecorView(...)");
            if (!this.f1222c) {
                decorView.postOnAnimation(new Runnable() { // from class: androidx.activity.b0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.e.b(this.f1235a);
                    }
                });
            } else if (Intrinsics.g(Looper.myLooper(), Looper.getMainLooper())) {
                decorView.invalidate();
            } else {
                decorView.postInvalidate();
            }
        }

        public final void f(@qd.m Runnable runnable) {
            this.f1221b = runnable;
        }

        public final void g(boolean z10) {
            this.f1222c = z10;
        }

        @Override // androidx.activity.ComponentActivity.d
        public void g1(@qd.l View view) {
            Intrinsics.p(view, "view");
            if (this.f1222c) {
                return;
            }
            this.f1222c = true;
            view.getViewTreeObserver().addOnDrawListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnDrawListener
        public void onDraw() {
            Runnable runnable = this.f1221b;
            if (runnable == null) {
                if (SystemClock.uptimeMillis() > this.f1220a) {
                    this.f1222c = false;
                    ComponentActivity.this.getWindow().getDecorView().post(this);
                    return;
                }
                return;
            }
            runnable.run();
            this.f1221b = null;
            if (ComponentActivity.this.getFullyDrawnReporter().e()) {
                this.f1222c = false;
                ComponentActivity.this.getWindow().getDecorView().post(this);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentActivity.this.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
        }
    }

    /* JADX INFO: compiled from: ComponentActivity.kt */
    @Metadata(d1 = {"\u0000)\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001JI\u0010\f\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00062\u0006\u0010\b\u001a\u00028\u00002\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"androidx/activity/ComponentActivity$f", "Landroidx/activity/result/m;", "I", "O", "", "requestCode", "Lb/a;", "contract", "input", "Landroidx/core/app/g;", "options", "", "k", "(ILb/a;Ljava/lang/Object;Landroidx/core/app/g;)V", "activity"}, k = 1, mv = {2, 0, 0}, xi = 48)
    public static final class f extends androidx.activity.result.m {
        f() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void u(f fVar, int i10, a.C0670a c0670a) {
            fVar.g(i10, c0670a.a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void v(f fVar, int i10, IntentSender.SendIntentException sendIntentException) {
            fVar.f(i10, 0, new Intent().setAction("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.SEND_INTENT_EXCEPTION", sendIntentException));
        }

        @Override // androidx.activity.result.m
        public <I, O> void k(final int i10, b.a<I, O> contract, I i11, androidx.core.app.g gVar) {
            Bundle bundleP;
            final int i12;
            Intrinsics.p(contract, "contract");
            ComponentActivity componentActivity = ComponentActivity.this;
            final a.C0670a<O> c0670aB = contract.b(componentActivity, i11);
            if (c0670aB != null) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.c0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.f.u(this.f1244a, i10, c0670aB);
                    }
                });
                return;
            }
            Intent intentA = contract.a(componentActivity, i11);
            if (intentA.getExtras() != null) {
                Bundle extras = intentA.getExtras();
                Intrinsics.m(extras);
                if (extras.getClassLoader() == null) {
                    intentA.setExtrasClassLoader(componentActivity.getClassLoader());
                }
            }
            if (intentA.hasExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) {
                bundleP = intentA.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                intentA.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
            } else {
                bundleP = gVar != null ? gVar.p() : null;
            }
            Bundle bundle = bundleP;
            if ("androidx.activity.result.contract.action.REQUEST_PERMISSIONS".equals(intentA.getAction())) {
                String[] stringArrayExtra = intentA.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                if (stringArrayExtra == null) {
                    stringArrayExtra = new String[0];
                }
                androidx.core.app.b.k(componentActivity, stringArrayExtra, i10);
                return;
            }
            if (!"androidx.activity.result.contract.action.INTENT_SENDER_REQUEST".equals(intentA.getAction())) {
                componentActivity.startActivityForResult(intentA, i10, bundle);
                return;
            }
            IntentSenderRequest intentSenderRequest = (IntentSenderRequest) intentA.getParcelableExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST");
            try {
                Intrinsics.m(intentSenderRequest);
                i12 = i10;
            } catch (IntentSender.SendIntentException e10) {
                e = e10;
                i12 = i10;
            }
            try {
                componentActivity.startIntentSenderForResult(intentSenderRequest.d(), i12, intentSenderRequest.a(), intentSenderRequest.b(), intentSenderRequest.c(), 0, bundle);
                Unit unit = Unit.f107790a;
            } catch (IntentSender.SendIntentException e11) {
                e = e11;
                final IntentSender.SendIntentException sendIntentException = e;
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.d0
                    @Override // java.lang.Runnable
                    public final void run() {
                        ComponentActivity.f.v(this.f1367a, i12, sendIntentException);
                    }
                });
            }
        }
    }

    public ComponentActivity() {
        this.contextAwareHelper = new androidx.activity.contextaware.b();
        this.menuHostHelper = new androidx.core.view.q0(new Runnable() { // from class: androidx.activity.s
            @Override // java.lang.Runnable
            public final void run() {
                this.f1491a.invalidateMenu();
            }
        });
        androidx.savedstate.l lVarB = androidx.savedstate.l.f63059c.b(this);
        this.savedStateRegistryController = lVarB;
        this.reportFullyDrawnExecutor = createFullyDrawnExecutor();
        this.fullyDrawnReporter$delegate = LazyKt.c(new Function0() { // from class: androidx.activity.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentActivity.fullyDrawnReporter_delegate$lambda$0(this.f1492a);
            }
        });
        this.nextLocalRequestCode = new AtomicInteger();
        this.activityResultRegistry = new f();
        this.onConfigurationChangedListeners = new CopyOnWriteArrayList<>();
        this.onTrimMemoryListeners = new CopyOnWriteArrayList<>();
        this.onNewIntentListeners = new CopyOnWriteArrayList<>();
        this.onMultiWindowModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onPictureInPictureModeChangedListeners = new CopyOnWriteArrayList<>();
        this.onUserLeaveHintListeners = new CopyOnWriteArrayList<>();
        this.onBackPressedInput$delegate = LazyKt.c(new Function0() { // from class: androidx.activity.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentActivity.onBackPressedInput_delegate$lambda$0(this.f1493a);
            }
        });
        if (getLifecycle() == null) {
            throw new IllegalStateException("getLifecycle() returned null in ComponentActivity's constructor. Please make sure you are lazily constructing your Lifecycle in the first call to getLifecycle() rather than relying on field initialization.");
        }
        getLifecycle().c(new androidx.lifecycle.j0() { // from class: androidx.activity.v
            @Override // androidx.lifecycle.j0
            public final void k(androidx.lifecycle.o0 o0Var, d0.a aVar) {
                ComponentActivity._init_$lambda$1(this.f1499a, o0Var, aVar);
            }
        });
        getLifecycle().c(new androidx.lifecycle.j0() { // from class: androidx.activity.w
            @Override // androidx.lifecycle.j0
            public final void k(androidx.lifecycle.o0 o0Var, d0.a aVar) {
                ComponentActivity._init_$lambda$2(this.f1500a, o0Var, aVar);
            }
        });
        getLifecycle().c(new a());
        lVarB.c();
        androidx.lifecycle.p1.c(this);
        getSavedStateRegistry().d("android:support:activity-result", new j.b() { // from class: androidx.activity.x
            @Override // androidx.savedstate.j.b
            public final Bundle saveState() {
                return ComponentActivity._init_$lambda$3(this.f1502a);
            }
        });
        addOnContextAvailableListener(new androidx.activity.contextaware.d() { // from class: androidx.activity.y
            @Override // androidx.activity.contextaware.d
            public final void a(Context context) {
                ComponentActivity._init_$lambda$4(this.f1511a, context);
            }
        });
        this.defaultViewModelProviderFactory$delegate = LazyKt.c(new Function0() { // from class: androidx.activity.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentActivity.defaultViewModelProviderFactory_delegate$lambda$0(this.f1515a);
            }
        });
        this.onBackPressedDispatcher$delegate = LazyKt.c(new Function0() { // from class: androidx.activity.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentActivity.onBackPressedDispatcher_delegate$lambda$0(this.f1227a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$1(ComponentActivity componentActivity, androidx.lifecycle.o0 o0Var, d0.a event) {
        Window window;
        View viewPeekDecorView;
        Intrinsics.p(o0Var, "<unused var>");
        Intrinsics.p(event, "event");
        if (event != d0.a.ON_STOP || (window = componentActivity.getWindow()) == null || (viewPeekDecorView = window.peekDecorView()) == null) {
            return;
        }
        viewPeekDecorView.cancelPendingInputEvents();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$2(ComponentActivity componentActivity, androidx.lifecycle.o0 o0Var, d0.a event) {
        Intrinsics.p(o0Var, "<unused var>");
        Intrinsics.p(event, "event");
        if (event == d0.a.ON_DESTROY) {
            componentActivity.contextAwareHelper.b();
            if (!componentActivity.isChangingConfigurations()) {
                componentActivity.getViewModelStore().a();
            }
            componentActivity.reportFullyDrawnExecutor.G2();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bundle _init_$lambda$3(ComponentActivity componentActivity) {
        Bundle bundle = new Bundle();
        componentActivity.activityResultRegistry.m(bundle);
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$4(ComponentActivity componentActivity, Context it) {
        Intrinsics.p(it, "it");
        Bundle bundleA = componentActivity.getSavedStateRegistry().a("android:support:activity-result");
        if (bundleA != null) {
            componentActivity.activityResultRegistry.l(bundleA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    @androidx.annotation.x0(33)
    public final void addObserverForBackInvoker(final j1 j1Var) {
        getLifecycle().c(new androidx.lifecycle.j0() { // from class: androidx.activity.q
            @Override // androidx.lifecycle.j0
            public final void k(androidx.lifecycle.o0 o0Var, d0.a aVar) {
                ComponentActivity.addObserverForBackInvoker$lambda$0(j1Var, this, o0Var, aVar);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void addObserverForBackInvoker$lambda$0(j1 j1Var, ComponentActivity componentActivity, androidx.lifecycle.o0 o0Var, d0.a event) {
        Intrinsics.p(o0Var, "<unused var>");
        Intrinsics.p(event, "event");
        if (event == d0.a.ON_CREATE) {
            OnBackInvokedDispatcher onBackInvokedDispatcher = componentActivity.getOnBackInvokedDispatcher();
            Intrinsics.o(onBackInvokedDispatcher, "getOnBackInvokedDispatcher(...)");
            j1Var.o(onBackInvokedDispatcher);
        }
    }

    private final d createFullyDrawnExecutor() {
        return new e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.lifecycle.u1 defaultViewModelProviderFactory_delegate$lambda$0(ComponentActivity componentActivity) {
        return new androidx.lifecycle.u1(componentActivity.getApplication(), componentActivity, componentActivity.getIntent() != null ? componentActivity.getIntent().getExtras() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void ensureViewModelStore() {
        if (this._viewModelStore == null) {
            c cVar = (c) getLastNonConfigurationInstance();
            if (cVar != null) {
                this._viewModelStore = cVar.b();
            }
            if (this._viewModelStore == null) {
                this._viewModelStore = new n2();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final x0 fullyDrawnReporter_delegate$lambda$0(final ComponentActivity componentActivity) {
        return new x0(componentActivity.reportFullyDrawnExecutor, new Function0() { // from class: androidx.activity.r
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return ComponentActivity.fullyDrawnReporter_delegate$lambda$0$0(this.f1427a);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit fullyDrawnReporter_delegate$lambda$0$0(ComponentActivity componentActivity) {
        componentActivity.reportFullyDrawn();
        return Unit.f107790a;
    }

    private final androidx.navigationevent.a getOnBackPressedInput() {
        return (androidx.navigationevent.a) this.onBackPressedInput$delegate.getValue();
    }

    private static /* synthetic */ void getSavedStateRegistryController$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final j1 onBackPressedDispatcher_delegate$lambda$0(final ComponentActivity componentActivity) {
        final j1 j1Var = new j1(new Runnable() { // from class: androidx.activity.o
            @Override // java.lang.Runnable
            public final void run() {
                ComponentActivity.onBackPressedDispatcher_delegate$lambda$0$0(this.f1414a);
            }
        }, null);
        if (Build.VERSION.SDK_INT >= 33) {
            if (!Intrinsics.g(Looper.myLooper(), Looper.getMainLooper())) {
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: androidx.activity.p
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.f1417a.addObserverForBackInvoker(j1Var);
                    }
                });
                return j1Var;
            }
            componentActivity.addObserverForBackInvoker(j1Var);
        }
        return j1Var;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBackPressedDispatcher_delegate$lambda$0$0(ComponentActivity componentActivity) {
        try {
            super.onBackPressed();
        } catch (IllegalStateException e10) {
            if (!Intrinsics.g(e10.getMessage(), "Can not perform this action after onSaveInstanceState")) {
                throw e10;
            }
        } catch (NullPointerException e11) {
            if (!Intrinsics.g(e11.getMessage(), "Attempt to invoke virtual method 'android.os.Handler android.app.FragmentHostCallback.getHandler()' on a null object reference")) {
                throw e11;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final androidx.navigationevent.a onBackPressedInput_delegate$lambda$0(ComponentActivity componentActivity) {
        androidx.navigationevent.a aVar = new androidx.navigationevent.a();
        componentActivity.getNavigationEventDispatcher().d(aVar);
        return aVar;
    }

    @Override // android.app.Activity
    public void addContentView(@qd.m View view, @qd.m ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        d dVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.o(decorView, "getDecorView(...)");
        dVar.g1(decorView);
        super.addContentView(view, layoutParams);
    }

    @Override // androidx.core.view.n0
    public void addMenuProvider(@qd.l androidx.core.view.t0 provider) {
        Intrinsics.p(provider, "provider");
        this.menuHostHelper.c(provider);
    }

    @Override // androidx.core.content.d0
    public final void addOnConfigurationChangedListener(@qd.l androidx.core.util.e<Configuration> listener) {
        Intrinsics.p(listener, "listener");
        this.onConfigurationChangedListeners.add(listener);
    }

    @Override // androidx.activity.contextaware.a
    public final void addOnContextAvailableListener(@qd.l androidx.activity.contextaware.d listener) {
        Intrinsics.p(listener, "listener");
        this.contextAwareHelper.a(listener);
    }

    @Override // androidx.core.app.e0
    public final void addOnMultiWindowModeChangedListener(@qd.l androidx.core.util.e<androidx.core.app.s> listener) {
        Intrinsics.p(listener, "listener");
        this.onMultiWindowModeChangedListeners.add(listener);
    }

    @Override // androidx.core.app.f0
    public final void addOnNewIntentListener(@qd.l androidx.core.util.e<Intent> listener) {
        Intrinsics.p(listener, "listener");
        this.onNewIntentListeners.add(listener);
    }

    @Override // androidx.core.app.g0
    public final void addOnPictureInPictureModeChangedListener(@qd.l androidx.core.util.e<androidx.core.app.l0> listener) {
        Intrinsics.p(listener, "listener");
        this.onPictureInPictureModeChangedListeners.add(listener);
    }

    @Override // androidx.core.content.e0
    public final void addOnTrimMemoryListener(@qd.l androidx.core.util.e<Integer> listener) {
        Intrinsics.p(listener, "listener");
        this.onTrimMemoryListeners.add(listener);
    }

    @Override // androidx.core.app.h0
    public final void addOnUserLeaveHintListener(@qd.l Runnable listener) {
        Intrinsics.p(listener, "listener");
        this.onUserLeaveHintListeners.add(listener);
    }

    @Override // androidx.activity.result.n
    @qd.l
    public final androidx.activity.result.m getActivityResultRegistry() {
        return this.activityResultRegistry;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.lifecycle.a0
    @androidx.annotation.i
    @qd.l
    public x2.a getDefaultViewModelCreationExtras() {
        x2.f fVar = new x2.f(0 == true ? 1 : 0, 1, 0 == true ? 1 : 0);
        if (getApplication() != null) {
            fVar.c(k2.a.f46854h, getApplication());
        }
        fVar.c(androidx.lifecycle.p1.f46894c, this);
        fVar.c(androidx.lifecycle.p1.f46895d, this);
        Intent intent = getIntent();
        Bundle extras = intent != null ? intent.getExtras() : null;
        if (extras != null) {
            fVar.c(androidx.lifecycle.p1.f46896e, extras);
        }
        return fVar;
    }

    @Override // androidx.lifecycle.a0
    @qd.l
    public k2.c getDefaultViewModelProviderFactory() {
        return (k2.c) this.defaultViewModelProviderFactory$delegate.getValue();
    }

    @Override // androidx.activity.z0
    @qd.l
    public x0 getFullyDrawnReporter() {
        return (x0) this.fullyDrawnReporter$delegate.getValue();
    }

    @Deprecated(message = "Use a {@link androidx.lifecycle.ViewModel} to store non config state.")
    @qd.m
    public Object getLastCustomNonConfigurationInstance() {
        c cVar = (c) getLastNonConfigurationInstance();
        if (cVar != null) {
            return cVar.a();
        }
        return null;
    }

    @Override // androidx.core.app.ComponentActivity, androidx.lifecycle.o0
    @qd.l
    public androidx.lifecycle.d0 getLifecycle() {
        return super.getLifecycle();
    }

    @Override // androidx.navigationevent.d
    @qd.l
    public androidx.navigationevent.c getNavigationEventDispatcher() {
        return getOnBackPressedDispatcher().k();
    }

    @Override // androidx.activity.l1
    @qd.l
    public final j1 getOnBackPressedDispatcher() {
        return (j1) this.onBackPressedDispatcher$delegate.getValue();
    }

    @Override // androidx.savedstate.m
    @qd.l
    public final androidx.savedstate.j getSavedStateRegistry() {
        return this.savedStateRegistryController.b();
    }

    @Override // androidx.lifecycle.o2
    @qd.l
    public n2 getViewModelStore() {
        if (getApplication() == null) {
            throw new IllegalStateException("Your activity is not yet attached to the Application instance. You can't request ViewModel before onCreate call.");
        }
        ensureViewModelStore();
        n2 n2Var = this._viewModelStore;
        Intrinsics.m(n2Var);
        return n2Var;
    }

    @androidx.annotation.i
    public void initializeViewTreeOwners() {
        View decorView = getWindow().getDecorView();
        Intrinsics.o(decorView, "getDecorView(...)");
        q2.b(decorView, this);
        View decorView2 = getWindow().getDecorView();
        Intrinsics.o(decorView2, "getDecorView(...)");
        s2.b(decorView2, this);
        View decorView3 = getWindow().getDecorView();
        Intrinsics.o(decorView3, "getDecorView(...)");
        androidx.savedstate.r.b(decorView3, this);
        View decorView4 = getWindow().getDecorView();
        Intrinsics.o(decorView4, "getDecorView(...)");
        w1.b(decorView4, this);
        View decorView5 = getWindow().getDecorView();
        Intrinsics.o(decorView5, "getDecorView(...)");
        v1.b(decorView5, this);
        View decorView6 = getWindow().getDecorView();
        Intrinsics.o(decorView6, "getDecorView(...)");
        androidx.navigationevent.r.b(decorView6, this);
    }

    @Override // androidx.core.view.n0
    public void invalidateMenu() {
        invalidateOptionsMenu();
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      with the appropriate {@link ActivityResultContract} and handling the result in the\n      {@link ActivityResultCallback#onActivityResult(Object) callback}.")
    @androidx.annotation.i
    protected void onActivityResult(int i10, int i11, @qd.m Intent intent) {
        if (this.activityResultRegistry.f(i10, i11, intent)) {
            return;
        }
        super.onActivityResult(i10, i11, intent);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the\n      {@link OnBackPressedDispatcher} via {@link #getOnBackPressedDispatcher()}.\n      The OnBackPressedDispatcher controls how back button events are dispatched\n      to one or more {@link OnBackPressedCallback} objects.")
    @androidx.annotation.i
    @androidx.annotation.l0
    public void onBackPressed() {
        getOnBackPressedInput().t();
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks
    @androidx.annotation.i
    public void onConfigurationChanged(@qd.l Configuration newConfig) {
        Intrinsics.p(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        Iterator<androidx.core.util.e<Configuration>> it = this.onConfigurationChangedListeners.iterator();
        Intrinsics.o(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(newConfig);
        }
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(@qd.m Bundle bundle) {
        this.savedStateRegistryController.d(bundle);
        this.contextAwareHelper.c(this);
        super.onCreate(bundle);
        androidx.lifecycle.k1.f46846b.d(this);
        int i10 = this.contentLayoutId;
        if (i10 != 0) {
            setContentView(i10);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onCreatePanelMenu(int i10, @qd.l Menu menu) {
        Intrinsics.p(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onCreatePanelMenu(i10, menu);
        this.menuHostHelper.f(menu, getMenuInflater());
        return true;
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onMenuItemSelected(int i10, @qd.l MenuItem item) {
        Intrinsics.p(item, "item");
        if (super.onMenuItemSelected(i10, item)) {
            return true;
        }
        if (i10 == 0) {
            return this.menuHostHelper.h(item);
        }
        return false;
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in android.app.Activity")
    @androidx.annotation.i
    public void onMultiWindowModeChanged(boolean z10) {
        if (this.dispatchingOnMultiWindowModeChanged) {
            return;
        }
        Iterator<androidx.core.util.e<androidx.core.app.s>> it = this.onMultiWindowModeChangedListeners.iterator();
        Intrinsics.o(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(new androidx.core.app.s(z10));
        }
    }

    @Override // android.app.Activity
    @androidx.annotation.i
    protected void onNewIntent(@qd.l Intent intent) {
        Intrinsics.p(intent, "intent");
        super.onNewIntent(intent);
        Iterator<androidx.core.util.e<Intent>> it = this.onNewIntentListeners.iterator();
        Intrinsics.o(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(intent);
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public void onPanelClosed(int i10, @qd.l Menu menu) {
        Intrinsics.p(menu, "menu");
        this.menuHostHelper.g(menu);
        super.onPanelClosed(i10, menu);
    }

    @Override // android.app.Activity
    @Deprecated(message = "Deprecated in android.app.Activity")
    @androidx.annotation.i
    public void onPictureInPictureModeChanged(boolean z10) {
        if (this.dispatchingOnPictureInPictureModeChanged) {
            return;
        }
        Iterator<androidx.core.util.e<androidx.core.app.l0>> it = this.onPictureInPictureModeChangedListeners.iterator();
        Intrinsics.o(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(new androidx.core.app.l0(z10));
        }
    }

    @Override // android.app.Activity, android.view.Window.Callback
    public boolean onPreparePanel(int i10, @qd.m View view, @qd.l Menu menu) {
        Intrinsics.p(menu, "menu");
        if (i10 != 0) {
            return true;
        }
        super.onPreparePanel(i10, view, menu);
        this.menuHostHelper.i(menu);
        return true;
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)} passing\n      in a {@link RequestMultiplePermissions} object for the {@link ActivityResultContract} and\n      handling the result in the {@link ActivityResultCallback#onActivityResult(Object) callback}.")
    @androidx.annotation.i
    public void onRequestPermissionsResult(int i10, @qd.l String[] permissions, @qd.l int[] grantResults) {
        Intrinsics.p(permissions, "permissions");
        Intrinsics.p(grantResults, "grantResults");
        if (this.activityResultRegistry.f(i10, -1, new Intent().putExtra("androidx.activity.result.contract.extra.PERMISSIONS", permissions).putExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS", grantResults))) {
            return;
        }
        super.onRequestPermissionsResult(i10, permissions, grantResults);
    }

    @Deprecated(message = "Use a {@link androidx.lifecycle.ViewModel} to store non config state.")
    @qd.m
    public Object onRetainCustomNonConfigurationInstance() {
        return null;
    }

    @Override // android.app.Activity
    @qd.m
    public final Object onRetainNonConfigurationInstance() {
        c cVar;
        Object objOnRetainCustomNonConfigurationInstance = onRetainCustomNonConfigurationInstance();
        n2 n2VarB = this._viewModelStore;
        if (n2VarB == null && (cVar = (c) getLastNonConfigurationInstance()) != null) {
            n2VarB = cVar.b();
        }
        if (n2VarB == null && objOnRetainCustomNonConfigurationInstance == null) {
            return null;
        }
        c cVar2 = new c();
        cVar2.c(objOnRetainCustomNonConfigurationInstance);
        cVar2.d(n2VarB);
        return cVar2;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    @androidx.annotation.i
    protected void onSaveInstanceState(@qd.l Bundle outState) {
        Intrinsics.p(outState, "outState");
        if (getLifecycle() instanceof androidx.lifecycle.q0) {
            androidx.lifecycle.d0 lifecycle = getLifecycle();
            Intrinsics.n(lifecycle, "null cannot be cast to non-null type androidx.lifecycle.LifecycleRegistry");
            ((androidx.lifecycle.q0) lifecycle).v(d0.b.CREATED);
        }
        super.onSaveInstanceState(outState);
        this.savedStateRegistryController.e(outState);
    }

    @Override // android.app.Activity, android.content.ComponentCallbacks2
    @androidx.annotation.i
    public void onTrimMemory(int i10) {
        super.onTrimMemory(i10);
        Iterator<androidx.core.util.e<Integer>> it = this.onTrimMemoryListeners.iterator();
        Intrinsics.o(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().accept(Integer.valueOf(i10));
        }
    }

    @Override // android.app.Activity
    @androidx.annotation.i
    protected void onUserLeaveHint() {
        super.onUserLeaveHint();
        Iterator<Runnable> it = this.onUserLeaveHintListeners.iterator();
        Intrinsics.o(it, "iterator(...)");
        while (it.hasNext()) {
            it.next().run();
        }
    }

    @Override // androidx.activity.contextaware.a
    @qd.m
    public Context peekAvailableContext() {
        return this.contextAwareHelper.d();
    }

    @Override // androidx.activity.result.b
    @qd.l
    public final <I, O> androidx.activity.result.i<I> registerForActivityResult(@qd.l b.a<I, O> contract, @qd.l androidx.activity.result.m registry, @qd.l androidx.activity.result.a<O> callback) {
        Intrinsics.p(contract, "contract");
        Intrinsics.p(registry, "registry");
        Intrinsics.p(callback, "callback");
        return registry.n("activity_rq#" + this.nextLocalRequestCode.getAndIncrement(), this, contract, callback);
    }

    @Override // androidx.core.view.n0
    public void removeMenuProvider(@qd.l androidx.core.view.t0 provider) {
        Intrinsics.p(provider, "provider");
        this.menuHostHelper.j(provider);
    }

    @Override // androidx.core.content.d0
    public final void removeOnConfigurationChangedListener(@qd.l androidx.core.util.e<Configuration> listener) {
        Intrinsics.p(listener, "listener");
        this.onConfigurationChangedListeners.remove(listener);
    }

    @Override // androidx.activity.contextaware.a
    public final void removeOnContextAvailableListener(@qd.l androidx.activity.contextaware.d listener) {
        Intrinsics.p(listener, "listener");
        this.contextAwareHelper.e(listener);
    }

    @Override // androidx.core.app.e0
    public final void removeOnMultiWindowModeChangedListener(@qd.l androidx.core.util.e<androidx.core.app.s> listener) {
        Intrinsics.p(listener, "listener");
        this.onMultiWindowModeChangedListeners.remove(listener);
    }

    @Override // androidx.core.app.f0
    public final void removeOnNewIntentListener(@qd.l androidx.core.util.e<Intent> listener) {
        Intrinsics.p(listener, "listener");
        this.onNewIntentListeners.remove(listener);
    }

    @Override // androidx.core.app.g0
    public final void removeOnPictureInPictureModeChangedListener(@qd.l androidx.core.util.e<androidx.core.app.l0> listener) {
        Intrinsics.p(listener, "listener");
        this.onPictureInPictureModeChangedListeners.remove(listener);
    }

    @Override // androidx.core.content.e0
    public final void removeOnTrimMemoryListener(@qd.l androidx.core.util.e<Integer> listener) {
        Intrinsics.p(listener, "listener");
        this.onTrimMemoryListeners.remove(listener);
    }

    @Override // androidx.core.app.h0
    public final void removeOnUserLeaveHintListener(@qd.l Runnable listener) {
        Intrinsics.p(listener, "listener");
        this.onUserLeaveHintListeners.remove(listener);
    }

    @Override // android.app.Activity
    public void reportFullyDrawn() {
        try {
            if (androidx.tracing.b.i()) {
                androidx.tracing.b.c("reportFullyDrawn() for ComponentActivity");
            }
            super.reportFullyDrawn();
            getFullyDrawnReporter().d();
            Trace.endSection();
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(@androidx.annotation.j0 int i10) {
        initializeViewTreeOwners();
        d dVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.o(decorView, "getDecorView(...)");
        dVar.g1(decorView);
        super.setContentView(i10);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartActivityForResult} object for the {@link ActivityResultContract}.")
    public void startActivityForResult(@qd.l Intent intent, int i10) {
        Intrinsics.p(intent, "intent");
        super.startActivityForResult(intent, i10);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartIntentSenderForResult} object for the\n      {@link ActivityResultContract}.")
    public void startIntentSenderForResult(@qd.l IntentSender intent, int i10, @qd.m Intent intent2, int i11, int i12, int i13) throws IntentSender.SendIntentException {
        Intrinsics.p(intent, "intent");
        super.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13);
    }

    @Override // androidx.core.view.n0
    public void addMenuProvider(@qd.l androidx.core.view.t0 provider, @qd.l androidx.lifecycle.o0 owner) {
        Intrinsics.p(provider, "provider");
        Intrinsics.p(owner, "owner");
        this.menuHostHelper.d(provider, owner);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartActivityForResult} object for the {@link ActivityResultContract}.")
    public void startActivityForResult(@qd.l Intent intent, int i10, @qd.m Bundle bundle) {
        Intrinsics.p(intent, "intent");
        super.startActivityForResult(intent, i10, bundle);
    }

    @Override // android.app.Activity
    @Deprecated(message = "This method has been deprecated in favor of using the Activity Result API\n      which brings increased type safety via an {@link ActivityResultContract} and the prebuilt\n      contracts for common intents available in\n      {@link androidx.activity.result.contract.ActivityResultContracts}, provides hooks for\n      testing, and allow receiving results in separate, testable classes independent from your\n      activity. Use\n      {@link #registerForActivityResult(ActivityResultContract, ActivityResultCallback)}\n      passing in a {@link StartIntentSenderForResult} object for the\n      {@link ActivityResultContract}.")
    public void startIntentSenderForResult(@qd.l IntentSender intent, int i10, @qd.m Intent intent2, int i11, int i12, int i13, @qd.m Bundle bundle) throws IntentSender.SendIntentException {
        Intrinsics.p(intent, "intent");
        super.startIntentSenderForResult(intent, i10, intent2, i11, i12, i13, bundle);
    }

    @Override // androidx.core.view.n0
    @SuppressLint({"LambdaLast"})
    public void addMenuProvider(@qd.l androidx.core.view.t0 provider, @qd.l androidx.lifecycle.o0 owner, @qd.l d0.b state) {
        Intrinsics.p(provider, "provider");
        Intrinsics.p(owner, "owner");
        Intrinsics.p(state, "state");
        this.menuHostHelper.e(provider, owner, state);
    }

    @Override // androidx.activity.result.b
    @qd.l
    public final <I, O> androidx.activity.result.i<I> registerForActivityResult(@qd.l b.a<I, O> contract, @qd.l androidx.activity.result.a<O> callback) {
        Intrinsics.p(contract, "contract");
        Intrinsics.p(callback, "callback");
        return registerForActivityResult(contract, this.activityResultRegistry, callback);
    }

    @Override // android.app.Activity
    @androidx.annotation.i
    @androidx.annotation.x0(api = 26)
    public void onMultiWindowModeChanged(boolean z10, @qd.l Configuration newConfig) {
        Intrinsics.p(newConfig, "newConfig");
        this.dispatchingOnMultiWindowModeChanged = true;
        try {
            super.onMultiWindowModeChanged(z10, newConfig);
            this.dispatchingOnMultiWindowModeChanged = false;
            Iterator<androidx.core.util.e<androidx.core.app.s>> it = this.onMultiWindowModeChangedListeners.iterator();
            Intrinsics.o(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().accept(new androidx.core.app.s(z10, newConfig));
            }
        } catch (Throwable th) {
            this.dispatchingOnMultiWindowModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    @androidx.annotation.i
    @androidx.annotation.x0(api = 26)
    public void onPictureInPictureModeChanged(boolean z10, @qd.l Configuration newConfig) {
        Intrinsics.p(newConfig, "newConfig");
        this.dispatchingOnPictureInPictureModeChanged = true;
        try {
            super.onPictureInPictureModeChanged(z10, newConfig);
            this.dispatchingOnPictureInPictureModeChanged = false;
            Iterator<androidx.core.util.e<androidx.core.app.l0>> it = this.onPictureInPictureModeChangedListeners.iterator();
            Intrinsics.o(it, "iterator(...)");
            while (it.hasNext()) {
                it.next().accept(new androidx.core.app.l0(z10, newConfig));
            }
        } catch (Throwable th) {
            this.dispatchingOnPictureInPictureModeChanged = false;
            throw th;
        }
    }

    @Override // android.app.Activity
    public void setContentView(@qd.m View view) {
        initializeViewTreeOwners();
        d dVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.o(decorView, "getDecorView(...)");
        dVar.g1(decorView);
        super.setContentView(view);
    }

    @Override // android.app.Activity
    public void setContentView(@qd.m View view, @qd.m ViewGroup.LayoutParams layoutParams) {
        initializeViewTreeOwners();
        d dVar = this.reportFullyDrawnExecutor;
        View decorView = getWindow().getDecorView();
        Intrinsics.o(decorView, "getDecorView(...)");
        dVar.g1(decorView);
        super.setContentView(view, layoutParams);
    }

    @androidx.annotation.o
    public ComponentActivity(@androidx.annotation.j0 int i10) {
        this();
        this.contentLayoutId = i10;
    }
}