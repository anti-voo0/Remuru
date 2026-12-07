package androidx.compose.ui.text.input;

import android.view.Choreographer;
import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.text.input.a0;
import androidx.compose.ui.text.input.b0;
import androidx.compose.ui.text.input.t;
import androidx.compose.ui.text.t4;
import java.util.concurrent.Executor;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: TextInputServiceAndroid.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003\u001a#\u0010\b\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u0013\u0010\f\u001a\u00020\u000b*\u00020\nH\u0000¢\u0006\u0004\b\f\u0010\r\u001a\u001f\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0017\u001a\u00020\u00148\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Landroid/view/inputmethod/EditorInfo;", "", "i", "(Landroid/view/inputmethod/EditorInfo;)V", "Landroidx/compose/ui/text/input/u;", "imeOptions", "Landroidx/compose/ui/text/input/y0;", "textFieldValue", "h", "(Landroid/view/inputmethod/EditorInfo;Landroidx/compose/ui/text/input/u;Landroidx/compose/ui/text/input/y0;)V", "Landroid/view/Choreographer;", "Ljava/util/concurrent/Executor;", "d", "(Landroid/view/Choreographer;)Ljava/util/concurrent/Executor;", "", "bits", "flag", "", "g", "(II)Z", "", "a", "Ljava/lang/String;", "DEBUG_CLASS", "ui"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTextInputServiceAndroid.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TextInputServiceAndroid.android.kt\nandroidx/compose/ui/text/input/TextInputServiceAndroid_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,582:1\n1#2:583\n*E\n"})
public final class f1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final String f36695a = "TextInputServiceAndroid";

    public static void b(Runnable runnable, long j10) {
        runnable.run();
    }

    @qd.l
    public static final Executor d(@qd.l Choreographer choreographer) {
        return new d1(choreographer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void e(Choreographer choreographer, final Runnable runnable) {
        choreographer.postFrameCallback(new Choreographer.FrameCallback() { // from class: androidx.compose.ui.text.input.e1
            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j10) {
                runnable.run();
            }
        });
    }

    private static final void f(Runnable runnable, long j10) {
        runnable.run();
    }

    private static final boolean g(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static final void h(@qd.l EditorInfo editorInfo, @qd.l u uVar, @qd.l y0 y0Var) {
        String strA;
        int iK = uVar.k();
        t.a aVar = t.f36758b;
        aVar.getClass();
        int i10 = 6;
        if (iK != t.f36760d) {
            aVar.getClass();
            if (iK == t.f36761e) {
                i10 = 1;
            } else {
                aVar.getClass();
                if (iK == t.f36762f) {
                    i10 = 2;
                } else {
                    aVar.getClass();
                    if (iK == t.f36766j) {
                        i10 = 5;
                    } else {
                        aVar.getClass();
                        if (iK == t.f36765i) {
                            i10 = 7;
                        } else {
                            aVar.getClass();
                            if (iK == t.f36763g) {
                                i10 = 3;
                            } else {
                                aVar.getClass();
                                if (iK == t.f36764h) {
                                    i10 = 4;
                                } else {
                                    aVar.getClass();
                                    if (iK != t.f36767k) {
                                        throw new IllegalStateException("invalid ImeAction");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else if (!uVar.n()) {
            i10 = 0;
        }
        editorInfo.imeOptions = i10;
        p0 p0VarM = uVar.m();
        if (p0VarM != null && (strA = p0VarM.a()) != null) {
            editorInfo.privateImeOptions = strA;
        }
        int iL = uVar.l();
        b0.a aVar2 = b0.f36631b;
        aVar2.getClass();
        if (iL == b0.f36633d) {
            editorInfo.inputType = 1;
        } else {
            aVar2.getClass();
            if (iL == b0.f36634e) {
                editorInfo.inputType = 1;
                editorInfo.imeOptions |= Integer.MIN_VALUE;
            } else {
                aVar2.getClass();
                if (iL == b0.f36635f) {
                    editorInfo.inputType = 2;
                } else {
                    aVar2.getClass();
                    if (iL == b0.f36636g) {
                        editorInfo.inputType = 3;
                    } else {
                        aVar2.getClass();
                        if (iL == b0.f36637h) {
                            editorInfo.inputType = 17;
                        } else {
                            aVar2.getClass();
                            if (iL == b0.f36638i) {
                                editorInfo.inputType = 33;
                            } else {
                                aVar2.getClass();
                                if (iL == b0.f36639j) {
                                    editorInfo.inputType = 129;
                                } else {
                                    aVar2.getClass();
                                    if (iL == b0.f36640k) {
                                        editorInfo.inputType = 18;
                                    } else {
                                        aVar2.getClass();
                                        if (iL != b0.f36641l) {
                                            throw new IllegalStateException("Invalid Keyboard Type");
                                        }
                                        editorInfo.inputType = 8194;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        if (!uVar.n() && g(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            int iK2 = uVar.k();
            aVar.getClass();
            if (iK2 == t.f36760d) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (g(editorInfo.inputType, 1)) {
            int i11 = uVar.i();
            a0.a aVar3 = a0.f36618b;
            aVar3.getClass();
            if (i11 == a0.f36621e) {
                editorInfo.inputType |= 4096;
            } else {
                aVar3.getClass();
                if (i11 == a0.f36622f) {
                    editorInfo.inputType |= 8192;
                } else {
                    aVar3.getClass();
                    if (i11 == a0.f36623g) {
                        editorInfo.inputType |= 16384;
                    }
                }
            }
            if (uVar.h()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = t4.n(y0Var.l());
        editorInfo.initialSelEnd = (int) (y0Var.l() & 4294967295L);
        androidx.core.view.inputmethod.a.k(editorInfo, y0Var.m());
        editorInfo.imeOptions |= 33554432;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void i(EditorInfo editorInfo) {
        if (androidx.emoji2.text.g.q()) {
            androidx.emoji2.text.g.c().G(editorInfo);
        }
    }
}