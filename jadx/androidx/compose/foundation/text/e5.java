package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.g5;
import androidx.compose.ui.input.key.b;
import kotlin.Metadata;

/* JADX INFO: compiled from: KeyMapping.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u001a\u0010\b\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Landroidx/compose/foundation/text/g5;", "systemShortcutModifiers", "Landroidx/compose/foundation/text/d5;", "a", "(I)Landroidx/compose/foundation/text/d5;", "Landroidx/compose/foundation/text/d5;", "b", "()Landroidx/compose/foundation/text/d5;", "defaultKeyMapping", "foundation"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class e5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @qd.l
    private static final d5 f13528a;

    /* JADX INFO: compiled from: KeyMapping.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/text/e5$a", "Landroidx/compose/foundation/text/d5;", "Landroidx/compose/ui/input/key/c;", "event", "Landroidx/compose/foundation/text/b5;", "a", "(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class a implements d5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ int f13529a;

        a(int i10) {
            this.f13529a = i10;
        }

        @Override // androidx.compose.foundation.text.d5
        public b5 a(KeyEvent keyEvent) {
            int iA = h5.a(keyEvent);
            int i10 = this.f13529a;
            g5.a aVar = g5.f13610b;
            aVar.getClass();
            if (iA == (i10 | g5.f13619k)) {
                long jA = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                androidx.compose.ui.input.key.b.f33566b.getClass();
                if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.f33687v0)) {
                    return b5.REDO;
                }
                return null;
            }
            if (iA == this.f13529a) {
                long jA2 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                b.a aVar2 = androidx.compose.ui.input.key.b.f33566b;
                aVar2.getClass();
                if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.Y)) {
                    aVar2.getClass();
                    if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.W0)) {
                        aVar2.getClass();
                        if (!androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.M4)) {
                            aVar2.getClass();
                            if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33663r0)) {
                                return b5.PASTE;
                            }
                            aVar2.getClass();
                            if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33675t0)) {
                                return b5.CUT;
                            }
                            aVar2.getClass();
                            if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.W)) {
                                return b5.SELECT_ALL;
                            }
                            aVar2.getClass();
                            if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33681u0)) {
                                return b5.REDO;
                            }
                            aVar2.getClass();
                            if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33687v0)) {
                                return b5.UNDO;
                            }
                            return null;
                        }
                    }
                }
                return b5.COPY;
            }
            aVar.getClass();
            if (iA == g5.f13619k) {
                long jA3 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                b.a aVar3 = androidx.compose.ui.input.key.b.f33566b;
                aVar3.getClass();
                if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33686v)) {
                    aVar3.getClass();
                    if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.G4)) {
                        aVar3.getClass();
                        if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33692w)) {
                            aVar3.getClass();
                            if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.H4)) {
                                aVar3.getClass();
                                if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33674t)) {
                                    aVar3.getClass();
                                    if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.E4)) {
                                        aVar3.getClass();
                                        if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33680u)) {
                                            aVar3.getClass();
                                            if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.F4)) {
                                                aVar3.getClass();
                                                if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33646o1)) {
                                                    aVar3.getClass();
                                                    if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.K4)) {
                                                        aVar3.getClass();
                                                        if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33652p1)) {
                                                            aVar3.getClass();
                                                            if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.L4)) {
                                                                aVar3.getClass();
                                                                if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.U0)) {
                                                                    aVar3.getClass();
                                                                    if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.I4)) {
                                                                        aVar3.getClass();
                                                                        if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.V0)) {
                                                                            aVar3.getClass();
                                                                            if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.J4)) {
                                                                                aVar3.getClass();
                                                                                if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.W0)) {
                                                                                    aVar3.getClass();
                                                                                    if (!androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.M4)) {
                                                                                        return null;
                                                                                    }
                                                                                }
                                                                                return b5.PASTE;
                                                                            }
                                                                        }
                                                                        return b5.SELECT_LINE_END;
                                                                    }
                                                                }
                                                                return b5.SELECT_LINE_START;
                                                            }
                                                        }
                                                        return b5.SELECT_PAGE_DOWN;
                                                    }
                                                }
                                                return b5.SELECT_PAGE_UP;
                                            }
                                        }
                                        return b5.SELECT_DOWN;
                                    }
                                }
                                return b5.SELECT_UP;
                            }
                        }
                        return b5.SELECT_RIGHT_CHAR;
                    }
                }
                return b5.SELECT_LEFT_CHAR;
            }
            aVar.getClass();
            if (iA != g5.f13615g) {
                return null;
            }
            long jA4 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
            b.a aVar4 = androidx.compose.ui.input.key.b.f33566b;
            aVar4.getClass();
            if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.f33686v)) {
                aVar4.getClass();
                if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.G4)) {
                    aVar4.getClass();
                    if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.f33692w)) {
                        aVar4.getClass();
                        if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.H4)) {
                            aVar4.getClass();
                            if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.f33674t)) {
                                aVar4.getClass();
                                if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.E4)) {
                                    aVar4.getClass();
                                    if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.f33680u)) {
                                        aVar4.getClass();
                                        if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.F4)) {
                                            aVar4.getClass();
                                            if (androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.f33698x)) {
                                                return b5.CENTER;
                                            }
                                            aVar4.getClass();
                                            if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.f33646o1)) {
                                                aVar4.getClass();
                                                if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.K4)) {
                                                    aVar4.getClass();
                                                    if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.f33652p1)) {
                                                        aVar4.getClass();
                                                        if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.L4)) {
                                                            aVar4.getClass();
                                                            if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.U0)) {
                                                                aVar4.getClass();
                                                                if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.I4)) {
                                                                    aVar4.getClass();
                                                                    if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.V0)) {
                                                                        aVar4.getClass();
                                                                        if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.J4)) {
                                                                            aVar4.getClass();
                                                                            if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.H0)) {
                                                                                aVar4.getClass();
                                                                                if (!androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.B2)) {
                                                                                    aVar4.getClass();
                                                                                    if (androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.I0)) {
                                                                                        return b5.DELETE_PREV_CHAR;
                                                                                    }
                                                                                    aVar4.getClass();
                                                                                    if (androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.J0)) {
                                                                                        return b5.DELETE_NEXT_CHAR;
                                                                                    }
                                                                                    aVar4.getClass();
                                                                                    if (androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.Z0)) {
                                                                                        return b5.PASTE;
                                                                                    }
                                                                                    aVar4.getClass();
                                                                                    if (androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.X0)) {
                                                                                        return b5.CUT;
                                                                                    }
                                                                                    aVar4.getClass();
                                                                                    if (androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.Y0)) {
                                                                                        return b5.COPY;
                                                                                    }
                                                                                    aVar4.getClass();
                                                                                    if (androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.C0)) {
                                                                                        return b5.TAB;
                                                                                    }
                                                                                    return null;
                                                                                }
                                                                            }
                                                                            return b5.NEW_LINE;
                                                                        }
                                                                    }
                                                                    return b5.LINE_END;
                                                                }
                                                            }
                                                            return b5.LINE_START;
                                                        }
                                                    }
                                                    return b5.PAGE_DOWN;
                                                }
                                            }
                                            return b5.PAGE_UP;
                                        }
                                    }
                                    return b5.DOWN;
                                }
                            }
                            return b5.UP;
                        }
                    }
                    return b5.RIGHT_CHAR;
                }
            }
            return b5.LEFT_CHAR;
        }
    }

    /* JADX INFO: compiled from: KeyMapping.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"androidx/compose/foundation/text/e5$b", "Landroidx/compose/foundation/text/d5;", "Landroidx/compose/ui/input/key/c;", "event", "Landroidx/compose/foundation/text/b5;", "a", "(Landroid/view/KeyEvent;)Landroidx/compose/foundation/text/b5;", "foundation"}, k = 1, mv = {2, 1, 0}, xi = 48)
    public static final class b implements d5 {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ d5 f13530a;

        b(d5 d5Var) {
            this.f13530a = d5Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:19:0x0048  */
        @Override // androidx.compose.foundation.text.d5
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public b5 a(KeyEvent keyEvent) {
            b5 b5Var;
            int iA = h5.a(keyEvent);
            long jA = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
            androidx.compose.ui.input.key.b.f33566b.getClass();
            b5 b5Var2 = null;
            if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.I0)) {
                g5.f13610b.getClass();
                b5Var = (iA == g5.f13615g || iA == g5.f13619k || iA == g5.f13622n) ? b5.DELETE_PREV_CHAR : (iA == g5.f13617i || iA == g5.f13621m) ? b5.DELETE_PREV_WORD : null;
            } else if (androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.H0) || androidx.compose.ui.input.key.b.P4(jA, androidx.compose.ui.input.key.b.B2)) {
                g5.f13610b.getClass();
                if (iA == g5.f13615g || iA == g5.f13619k || iA == g5.f13617i || iA == g5.f13621m) {
                    b5Var = b5.NEW_LINE;
                }
            }
            if (b5Var != null) {
                return b5Var;
            }
            int iA2 = h5.a(keyEvent);
            g5.f13610b.getClass();
            if (iA2 == g5.f13621m) {
                long jA2 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33686v) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.G4)) {
                    b5Var2 = b5.SELECT_LEFT_WORD;
                } else if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33692w) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.H4)) {
                    b5Var2 = b5.SELECT_RIGHT_WORD;
                } else if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33674t) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.E4)) {
                    b5Var2 = b5.SELECT_PREV_PARAGRAPH;
                } else if (androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.f33680u) || androidx.compose.ui.input.key.b.P4(jA2, androidx.compose.ui.input.key.b.F4)) {
                    b5Var2 = b5.SELECT_NEXT_PARAGRAPH;
                }
            } else if (iA2 == g5.f13617i) {
                long jA3 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                if (androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33686v) || androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.G4)) {
                    b5Var2 = b5.LEFT_WORD;
                } else if (androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33692w) || androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.H4)) {
                    b5Var2 = b5.RIGHT_WORD;
                } else if (androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33674t) || androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.E4)) {
                    b5Var2 = b5.PREV_PARAGRAPH;
                } else if (androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33680u) || androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.F4)) {
                    b5Var2 = b5.NEXT_PARAGRAPH;
                } else if (androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33579d0)) {
                    b5Var2 = b5.DELETE_PREV_CHAR;
                } else if (androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.J0)) {
                    b5Var2 = b5.DELETE_NEXT_WORD;
                } else if (androidx.compose.ui.input.key.b.P4(jA3, androidx.compose.ui.input.key.b.f33586e1)) {
                    b5Var2 = b5.DESELECT;
                }
            } else if (iA2 == g5.f13619k) {
                long jA4 = androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode());
                if (androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.U0) || androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.I4)) {
                    b5Var2 = b5.SELECT_LINE_START;
                } else if (androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.V0) || androidx.compose.ui.input.key.b.P4(jA4, androidx.compose.ui.input.key.b.J4)) {
                    b5Var2 = b5.SELECT_LINE_END;
                }
            } else if (iA2 == g5.f13616h && androidx.compose.ui.input.key.b.P4(androidx.compose.ui.input.key.j.a(keyEvent.getKeyCode()), androidx.compose.ui.input.key.b.J0)) {
                b5Var2 = b5.DELETE_TO_LINE_END;
            }
            return b5Var2 == null ? this.f13530a.a(keyEvent) : b5Var2;
        }
    }

    static {
        g5.f13610b.getClass();
        f13528a = new b(new a(g5.f13617i));
    }

    @qd.l
    public static final d5 a(int i10) {
        return new a(i10);
    }

    @qd.l
    public static final d5 b() {
        return f13528a;
    }
}