package androidx.vectordrawable.graphics.drawable;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.AnticipateOvershootInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.CycleInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import androidx.annotation.c1;
import androidx.annotation.o0;
import androidx.core.util.o;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: AnimationUtilsCompat.java */
/* JADX INFO: loaded from: classes3.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public class d {
    private d() {
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x00fd, code lost:
    
        if (r4 == null) goto L69;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x00ff, code lost:
    
        return r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x0107, code lost:
    
        throw new java.lang.RuntimeException("Failed to parse interpolator, no start tag found");
     */
    @o0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private static Interpolator a(@o0 Context context, @o0 XmlPullParser xmlPullParser) throws XmlPullParserException, IOException {
        AttributeSet attributeSetAsAttributeSet;
        Interpolator gVar;
        int depth = xmlPullParser.getDepth();
        Interpolator linearInterpolator = null;
        while (true) {
            int next = xmlPullParser.next();
            if ((next != 3 || xmlPullParser.getDepth() > depth) && next != 1) {
                if (next == 2) {
                    attributeSetAsAttributeSet = Xml.asAttributeSet(xmlPullParser);
                    String name = xmlPullParser.getName();
                    name.getClass();
                    switch (name) {
                        case "pathInterpolator":
                            gVar = new g(context, attributeSetAsAttributeSet, xmlPullParser);
                            break;
                        case "anticipateInterpolator":
                            gVar = new AnticipateInterpolator(context, attributeSetAsAttributeSet);
                            break;
                        case "linearInterpolator":
                            linearInterpolator = new LinearInterpolator();
                            continue;
                            break;
                        case "accelerateInterpolator":
                            gVar = new AccelerateInterpolator(context, attributeSetAsAttributeSet);
                            break;
                        case "bounceInterpolator":
                            linearInterpolator = new BounceInterpolator();
                            continue;
                            break;
                        case "overshootInterpolator":
                            gVar = new OvershootInterpolator(context, attributeSetAsAttributeSet);
                            break;
                        case "anticipateOvershootInterpolator":
                            gVar = new AnticipateOvershootInterpolator(context, attributeSetAsAttributeSet);
                            break;
                        case "decelerateInterpolator":
                            gVar = new DecelerateInterpolator(context, attributeSetAsAttributeSet);
                            break;
                        case "accelerateDecelerateInterpolator":
                            linearInterpolator = new AccelerateDecelerateInterpolator();
                            continue;
                            break;
                        case "cycleInterpolator":
                            gVar = new CycleInterpolator(context, attributeSetAsAttributeSet);
                            break;
                        default:
                            throw new RuntimeException("Unknown interpolator name: " + xmlPullParser.getName());
                    }
                    linearInterpolator = gVar;
                }
            }
        }
    }

    @o0
    public static Interpolator b(@o0 Context context, @androidx.annotation.a int i10) throws Resources.NotFoundException {
        Interpolator interpolatorLoadInterpolator = AnimationUtils.loadInterpolator(context, i10);
        o.e(interpolatorLoadInterpolator, "Failed to parse interpolator, no start tag found");
        return interpolatorLoadInterpolator;
    }
}