package androidx.core.view.accessibility;

import android.os.Bundle;
import android.view.View;
import androidx.annotation.c1;

/* JADX INFO: compiled from: AccessibilityViewCommand.java */
/* JADX INFO: loaded from: classes2.dex */
public interface i0 {

    /* JADX INFO: compiled from: AccessibilityViewCommand.java */
    public static abstract class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        Bundle f43840a;

        @c1({c1.a.LIBRARY_GROUP_PREFIX})
        public void a(Bundle bundle) {
            this.f43840a = bundle;
        }
    }

    /* JADX INFO: compiled from: AccessibilityViewCommand.java */
    public static final class b extends a {
        public boolean b() {
            return this.f43840a.getBoolean("ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN");
        }

        public int c() {
            return this.f43840a.getInt("ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT");
        }
    }

    /* JADX INFO: compiled from: AccessibilityViewCommand.java */
    public static final class c extends a {
        public String b() {
            return this.f43840a.getString("ACTION_ARGUMENT_HTML_ELEMENT_STRING");
        }
    }

    /* JADX INFO: compiled from: AccessibilityViewCommand.java */
    public static final class d extends a {
        public int b() {
            return this.f43840a.getInt("ACTION_ARGUMENT_MOVE_WINDOW_X");
        }

        public int c() {
            return this.f43840a.getInt("ACTION_ARGUMENT_MOVE_WINDOW_Y");
        }
    }

    /* JADX INFO: compiled from: AccessibilityViewCommand.java */
    public static final class e extends a {
        public int b() {
            return this.f43840a.getInt("android.view.accessibility.action.ARGUMENT_COLUMN_INT");
        }

        public int c() {
            return this.f43840a.getInt("android.view.accessibility.action.ARGUMENT_ROW_INT");
        }
    }

    /* JADX INFO: compiled from: AccessibilityViewCommand.java */
    public static final class f extends a {
        public float b() {
            return this.f43840a.getFloat("android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE");
        }
    }

    /* JADX INFO: compiled from: AccessibilityViewCommand.java */
    public static final class g extends a {
        public int b() {
            return this.f43840a.getInt("ACTION_ARGUMENT_SELECTION_END_INT");
        }

        public int c() {
            return this.f43840a.getInt("ACTION_ARGUMENT_SELECTION_START_INT");
        }
    }

    /* JADX INFO: compiled from: AccessibilityViewCommand.java */
    public static final class h extends a {
        public CharSequence b() {
            return this.f43840a.getCharSequence("ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE");
        }
    }

    boolean a(View view, a aVar);
}