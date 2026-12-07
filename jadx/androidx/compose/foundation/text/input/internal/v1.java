package androidx.compose.foundation.text.input.internal;

import android.view.inputmethod.EditorInfo;
import androidx.compose.ui.text.input.a0;
import androidx.compose.ui.text.input.b0;
import androidx.compose.ui.text.input.t;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;

/* JADX INFO: compiled from: EditorInfo.android.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a=\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007H\u0000¢\u0006\u0004\b\u000b\u0010\f\u001a\u001f\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, d2 = {"Landroid/view/inputmethod/EditorInfo;", "", "text", "Landroidx/compose/ui/text/t4;", "selection", "Landroidx/compose/ui/text/input/u;", "imeOptions", "", "", "contentMimeTypes", "", "b", "(Landroid/view/inputmethod/EditorInfo;Ljava/lang/CharSequence;JLandroidx/compose/ui/text/input/u;[Ljava/lang/String;)V", "", "bits", "flag", "", "a", "(II)Z", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nEditorInfo.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EditorInfo.android.kt\nandroidx/compose/foundation/text/input/internal/EditorInfo_androidKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,195:1\n1#2:196\n*E\n"})
public final class v1 {
    private static final boolean a(int i10, int i11) {
        return (i10 & i11) == i11;
    }

    public static final void b(@qd.l EditorInfo editorInfo, @qd.l CharSequence charSequence, long j10, @qd.l androidx.compose.ui.text.input.u uVar, @qd.m String[] strArr) {
        String strA;
        int iK = uVar.k();
        t.a aVar = androidx.compose.ui.text.input.t.f36758b;
        aVar.getClass();
        int i10 = 3;
        int i11 = 6;
        if (iK != androidx.compose.ui.text.input.t.f36760d) {
            aVar.getClass();
            if (iK == androidx.compose.ui.text.input.t.f36761e) {
                i11 = 1;
            } else {
                aVar.getClass();
                if (iK == androidx.compose.ui.text.input.t.f36762f) {
                    i11 = 2;
                } else {
                    aVar.getClass();
                    if (iK == androidx.compose.ui.text.input.t.f36766j) {
                        i11 = 5;
                    } else {
                        aVar.getClass();
                        if (iK == androidx.compose.ui.text.input.t.f36765i) {
                            i11 = 7;
                        } else {
                            aVar.getClass();
                            if (iK == androidx.compose.ui.text.input.t.f36763g) {
                                i11 = 3;
                            } else {
                                aVar.getClass();
                                if (iK == androidx.compose.ui.text.input.t.f36764h) {
                                    i11 = 4;
                                } else {
                                    aVar.getClass();
                                    if (iK != androidx.compose.ui.text.input.t.f36767k) {
                                        throw new IllegalStateException("invalid ImeAction");
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else if (!uVar.n()) {
            i11 = 0;
        }
        editorInfo.imeOptions = i11;
        androidx.compose.ui.text.input.p0 p0VarM = uVar.m();
        if (p0VarM != null && (strA = p0VarM.a()) != null) {
            editorInfo.privateImeOptions = strA;
        }
        j4.f14015a.a(editorInfo, uVar.j());
        int iL = uVar.l();
        b0.a aVar2 = androidx.compose.ui.text.input.b0.f36631b;
        aVar2.getClass();
        if (iL == androidx.compose.ui.text.input.b0.f36633d) {
            i10 = 1;
        } else {
            aVar2.getClass();
            if (iL == androidx.compose.ui.text.input.b0.f36634e) {
                editorInfo.imeOptions |= Integer.MIN_VALUE;
                i10 = 1;
            } else {
                aVar2.getClass();
                if (iL == androidx.compose.ui.text.input.b0.f36635f) {
                    i10 = 2;
                } else {
                    aVar2.getClass();
                    if (iL != androidx.compose.ui.text.input.b0.f36636g) {
                        aVar2.getClass();
                        if (iL == androidx.compose.ui.text.input.b0.f36637h) {
                            i10 = 17;
                        } else {
                            aVar2.getClass();
                            if (iL == androidx.compose.ui.text.input.b0.f36638i) {
                                i10 = 33;
                            } else {
                                aVar2.getClass();
                                if (iL == androidx.compose.ui.text.input.b0.f36639j) {
                                    i10 = 129;
                                } else {
                                    aVar2.getClass();
                                    if (iL == androidx.compose.ui.text.input.b0.f36640k) {
                                        i10 = 18;
                                    } else {
                                        aVar2.getClass();
                                        if (iL != androidx.compose.ui.text.input.b0.f36641l) {
                                            throw new IllegalStateException("Invalid Keyboard Type");
                                        }
                                        i10 = 8194;
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        editorInfo.inputType = i10;
        if (!uVar.n() && a(editorInfo.inputType, 1)) {
            editorInfo.inputType |= 131072;
            int iK2 = uVar.k();
            aVar.getClass();
            if (iK2 == androidx.compose.ui.text.input.t.f36760d) {
                editorInfo.imeOptions |= 1073741824;
            }
        }
        if (a(editorInfo.inputType, 1)) {
            int i12 = uVar.i();
            a0.a aVar3 = androidx.compose.ui.text.input.a0.f36618b;
            aVar3.getClass();
            if (i12 == androidx.compose.ui.text.input.a0.f36621e) {
                editorInfo.inputType |= 4096;
            } else {
                aVar3.getClass();
                if (i12 == androidx.compose.ui.text.input.a0.f36622f) {
                    editorInfo.inputType |= 8192;
                } else {
                    aVar3.getClass();
                    if (i12 == androidx.compose.ui.text.input.a0.f36623g) {
                        editorInfo.inputType |= 16384;
                    }
                }
            }
            if (uVar.h()) {
                editorInfo.inputType |= 32768;
            }
        }
        editorInfo.initialSelStart = androidx.compose.ui.text.t4.n(j10);
        editorInfo.initialSelEnd = (int) (j10 & 4294967295L);
        androidx.core.view.inputmethod.a.k(editorInfo, charSequence);
        if (strArr != null) {
            editorInfo.contentMimeTypes = strArr;
        }
        editorInfo.imeOptions |= androidx.compose.runtime.composer.linkbuffer.f.f30044c;
        if (androidx.compose.foundation.text.handwriting.m.a()) {
            int iL2 = uVar.l();
            aVar2.getClass();
            if (iL2 != androidx.compose.ui.text.input.b0.f36639j) {
                int iL3 = uVar.l();
                aVar2.getClass();
                if (iL3 != androidx.compose.ui.text.input.b0.f36640k) {
                    androidx.core.view.inputmethod.a.l(editorInfo, true);
                    u1.f14461a.a(editorInfo);
                    return;
                }
            }
        }
        androidx.core.view.inputmethod.a.l(editorInfo, false);
    }

    public static /* synthetic */ void c(EditorInfo editorInfo, CharSequence charSequence, long j10, androidx.compose.ui.text.input.u uVar, String[] strArr, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            strArr = null;
        }
        b(editorInfo, charSequence, j10, uVar, strArr);
    }
}