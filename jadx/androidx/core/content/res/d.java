package androidx.core.content.res;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.c1;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: compiled from: ComplexColorCompat.java */
/* JADX INFO: loaded from: classes2.dex */
@c1({c1.a.LIBRARY_GROUP_PREFIX})
public final class d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f42821d = "ComplexColorCompat";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Shader f42822a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ColorStateList f42823b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f42824c;

    private d(Shader shader, ColorStateList colorStateList, @androidx.annotation.l int i10) {
        this.f42822a = shader;
        this.f42823b = colorStateList;
        this.f42824c = i10;
    }

    private static d a(Resources resources, @androidx.annotation.n int i10, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i10);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return d(g.c(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            ColorStateList colorStateListB = c.b(resources, xml, attributeSetAsAttributeSet, theme);
            return new d(null, colorStateListB, colorStateListB.getDefaultColor());
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    static d b(@androidx.annotation.l int i10) {
        return new d(null, null, i10);
    }

    static d c(ColorStateList colorStateList) {
        return new d(null, colorStateList, colorStateList.getDefaultColor());
    }

    static d d(Shader shader) {
        return new d(shader, null, 0);
    }

    public static d g(Resources resources, @androidx.annotation.n int i10, Resources.Theme theme) {
        try {
            return a(resources, i10, theme);
        } catch (Exception unused) {
            return null;
        }
    }

    @androidx.annotation.l
    public int e() {
        return this.f42824c;
    }

    public Shader f() {
        return this.f42822a;
    }

    public boolean h() {
        return this.f42822a != null;
    }

    public boolean i() {
        ColorStateList colorStateList;
        return this.f42822a == null && (colorStateList = this.f42823b) != null && colorStateList.isStateful();
    }

    public boolean j(int[] iArr) {
        if (!i()) {
            return false;
        }
        ColorStateList colorStateList = this.f42823b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f42824c) {
            return false;
        }
        this.f42824c = colorForState;
        return true;
    }

    public void k(@androidx.annotation.l int i10) {
        this.f42824c = i10;
    }

    public boolean l() {
        return h() || this.f42824c != 0;
    }
}