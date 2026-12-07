package androidx.transition;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.ViewGroup;
import androidx.camera.camera2.internal.q2;
import java.io.IOException;
import java.lang.reflect.Constructor;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: TransitionInflater.java */
/* JADX INFO: loaded from: classes3.dex */
public class a0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?>[] f63553b = {Context.class, AttributeSet.class};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final androidx.collection.a<String, Constructor<?>> f63554c = new androidx.collection.a<>();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f63555a;

    private a0(Context context) {
        this.f63555a = context;
    }

    private Object a(AttributeSet attributeSet, Class<?> cls, String str) {
        Object objNewInstance;
        Class<? extends U> clsAsSubclass;
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        if (attributeValue == null) {
            throw new InflateException(androidx.camera.core.k.a(str, " tag must have a 'class' attribute"));
        }
        try {
            androidx.collection.a<String, Constructor<?>> aVar = f63554c;
            synchronized (aVar) {
                try {
                    Constructor constructor = (Constructor) aVar.get(attributeValue);
                    if (constructor == null && (clsAsSubclass = Class.forName(attributeValue, false, this.f63555a.getClassLoader()).asSubclass(cls)) != 0) {
                        constructor = clsAsSubclass.getConstructor(f63553b);
                        constructor.setAccessible(true);
                        aVar.put(attributeValue, constructor);
                    }
                    objNewInstance = constructor.newInstance(this.f63555a, attributeSet);
                } finally {
                }
            }
            return objNewInstance;
        } catch (Exception e10) {
            throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e10);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:82:0x017a, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private Transition b(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        TransitionSet transitionSet = transition instanceof TransitionSet ? (TransitionSet) transition : null;
        loop0: while (true) {
            Transition transitionSet2 = null;
            while (true) {
                int next = xmlPullParser.next();
                if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                    break loop0;
                }
                if (next == 2) {
                    String name = xmlPullParser.getName();
                    if ("fade".equals(name)) {
                        transitionSet2 = new Fade(this.f63555a, attributeSet);
                    } else if ("changeBounds".equals(name)) {
                        transitionSet2 = new ChangeBounds(this.f63555a, attributeSet);
                    } else if ("slide".equals(name)) {
                        transitionSet2 = new Slide(this.f63555a, attributeSet);
                    } else if ("explode".equals(name)) {
                        transitionSet2 = new Explode(this.f63555a, attributeSet);
                    } else if ("changeImageTransform".equals(name)) {
                        transitionSet2 = new ChangeImageTransform(this.f63555a, attributeSet);
                    } else if ("changeTransform".equals(name)) {
                        transitionSet2 = new ChangeTransform(this.f63555a, attributeSet);
                    } else if ("changeClipBounds".equals(name)) {
                        transitionSet2 = new ChangeClipBounds(this.f63555a, attributeSet);
                    } else if ("autoTransition".equals(name)) {
                        transitionSet2 = new AutoTransition(this.f63555a, attributeSet);
                    } else if ("changeScroll".equals(name)) {
                        transitionSet2 = new ChangeScroll(this.f63555a, attributeSet);
                    } else if ("transitionSet".equals(name)) {
                        transitionSet2 = new TransitionSet(this.f63555a, attributeSet);
                    } else if ("transition".equals(name)) {
                        transitionSet2 = (Transition) a(attributeSet, Transition.class, "transition");
                    } else if ("targets".equals(name)) {
                        e(xmlPullParser, attributeSet, transition);
                    } else if ("arcMotion".equals(name)) {
                        if (transition == null) {
                            throw new RuntimeException("Invalid use of arcMotion element");
                        }
                        transition.J0(new ArcMotion(this.f63555a, attributeSet));
                    } else if ("pathMotion".equals(name)) {
                        if (transition == null) {
                            throw new RuntimeException("Invalid use of pathMotion element");
                        }
                        transition.J0((PathMotion) a(attributeSet, PathMotion.class, "pathMotion"));
                    } else {
                        if (!"patternPathMotion".equals(name)) {
                            throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                        }
                        if (transition == null) {
                            throw new RuntimeException("Invalid use of patternPathMotion element");
                        }
                        transition.J0(new PatternPathMotion(this.f63555a, attributeSet));
                    }
                    if (transitionSet2 == null) {
                        continue;
                    } else {
                        if (!xmlPullParser.isEmptyElementTag()) {
                            b(xmlPullParser, attributeSet, transitionSet2);
                        }
                        if (transitionSet != null) {
                            break;
                        }
                        if (transition != null) {
                            throw new InflateException("Could not add transition to another transition.");
                        }
                    }
                }
            }
            transitionSet.T0(transitionSet2);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0051, code lost:
    
        return r1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private c0 c(XmlPullParser xmlPullParser, AttributeSet attributeSet, ViewGroup viewGroup) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        c0 c0Var = null;
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("transitionManager")) {
                    c0Var = new c0();
                } else {
                    if (!name.equals("transition") || c0Var == null) {
                        break;
                    }
                    h(attributeSet, xmlPullParser, viewGroup, c0Var);
                }
            }
        }
        throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
    }

    public static a0 d(Context context) {
        return new a0(context);
    }

    private void e(XmlPullParser xmlPullParser, AttributeSet attributeSet, Transition transition) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                if (!xmlPullParser.getName().equals("target")) {
                    throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                }
                TypedArray typedArrayObtainStyledAttributes = this.f63555a.obtainStyledAttributes(attributeSet, t.f63680a);
                int resourceId = !(xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "targetId") != null) ? 0 : typedArrayObtainStyledAttributes.getResourceId(1, 0);
                if (resourceId != 0) {
                    transition.d(resourceId);
                } else {
                    int resourceId2 = xmlPullParser.getAttributeValue("http://schemas.android.com/apk/res/android", "excludeId") != null ? typedArrayObtainStyledAttributes.getResourceId(2, 0) : 0;
                    if (resourceId2 != 0) {
                        transition.C(resourceId2, true);
                    } else {
                        String strM = androidx.core.content.res.n.m(typedArrayObtainStyledAttributes, xmlPullParser, "targetName", 4);
                        if (strM != null) {
                            transition.g(strM);
                        } else {
                            String strM2 = androidx.core.content.res.n.m(typedArrayObtainStyledAttributes, xmlPullParser, "excludeName", 5);
                            if (strM2 != null) {
                                transition.G(strM2, true);
                            } else {
                                String strM3 = androidx.core.content.res.n.m(typedArrayObtainStyledAttributes, xmlPullParser, "excludeClass", 3);
                                if (strM3 != null) {
                                    try {
                                        transition.E(Class.forName(strM3), true);
                                    } catch (ClassNotFoundException e10) {
                                        typedArrayObtainStyledAttributes.recycle();
                                        throw new RuntimeException(q2.a("Could not create ", strM3), e10);
                                    }
                                } else {
                                    String strM4 = androidx.core.content.res.n.m(typedArrayObtainStyledAttributes, xmlPullParser, "targetClass", 0);
                                    if (strM4 != null) {
                                        transition.f(Class.forName(strM4));
                                    }
                                }
                            }
                        }
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    private void h(AttributeSet attributeSet, XmlPullParser xmlPullParser, ViewGroup viewGroup, c0 c0Var) throws Resources.NotFoundException {
        Transition transitionF;
        TypedArray typedArrayObtainStyledAttributes = this.f63555a.obtainStyledAttributes(attributeSet, t.f63681b);
        int iL = androidx.core.content.res.n.l(typedArrayObtainStyledAttributes, xmlPullParser, "transition", 2, -1);
        int resourceId = !androidx.core.content.res.n.r(xmlPullParser, "fromScene") ? -1 : typedArrayObtainStyledAttributes.getResourceId(0, -1);
        r rVarD = resourceId < 0 ? null : r.d(viewGroup, resourceId, this.f63555a);
        int resourceId2 = androidx.core.content.res.n.r(xmlPullParser, "toScene") ? typedArrayObtainStyledAttributes.getResourceId(1, -1) : -1;
        r rVarD2 = resourceId2 >= 0 ? r.d(viewGroup, resourceId2, this.f63555a) : null;
        if (iL >= 0 && (transitionF = f(iL)) != null) {
            if (rVarD2 == null) {
                throw new RuntimeException(android.support.v4.media.a.a("No toScene for transition ID ", iL));
            }
            if (rVarD == null) {
                c0Var.n(rVarD2, transitionF);
            } else {
                c0Var.m(rVarD, rVarD2, transitionF);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public Transition f(int i10) {
        XmlResourceParser xml = this.f63555a.getResources().getXml(i10);
        try {
            try {
                return b(xml, Xml.asAttributeSet(xml), null);
            } catch (IOException e10) {
                throw new InflateException(xml.getPositionDescription() + ": " + e10.getMessage(), e10);
            } catch (XmlPullParserException e11) {
                throw new InflateException(e11.getMessage(), e11);
            }
        } finally {
            xml.close();
        }
    }

    public c0 g(int i10, ViewGroup viewGroup) {
        XmlResourceParser xml = this.f63555a.getResources().getXml(i10);
        try {
            try {
                return c(xml, Xml.asAttributeSet(xml), viewGroup);
            } catch (IOException e10) {
                InflateException inflateException = new InflateException(xml.getPositionDescription() + ": " + e10.getMessage());
                inflateException.initCause(e10);
                throw inflateException;
            } catch (XmlPullParserException e11) {
                InflateException inflateException2 = new InflateException(e11.getMessage());
                inflateException2.initCause(e11);
                throw inflateException2;
            }
        } finally {
            xml.close();
        }
    }
}