package d1;

import d1.e;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import kotlin.Metadata;
import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;

/* JADX INFO: compiled from: MultiPreviews.kt */
/* JADX INFO: loaded from: classes2.dex */
@Target({ElementType.METHOD, ElementType.ANNOTATION_TYPE})
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\b\u0003\b\u0087\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Ld1/k;", "", "<init>", "()V", "ui-tooling-preview"}, k = 1, mv = {2, 1, 0}, xi = 48)
@e.a({@e(device = "spec:width=411dp,height=891dp", name = "Phone", showSystemUi = true), @e(device = "spec:width=411dp,height=891dp,orientation=landscape,dpi=420", name = "Phone - Landscape", showSystemUi = true), @e(device = "spec:width=673dp,height=841dp", name = "Unfolded Foldable", showSystemUi = true), @e(device = "spec:width=1280dp,height=800dp,dpi=240,orientation=portrait", name = "Tablet", showSystemUi = true), @e(device = "spec:width=1280dp,height=800dp,dpi=240", name = "Tablet - Landscape", showSystemUi = true), @e(device = "spec:width=1920dp,height=1080dp,dpi=160", name = "Desktop", showSystemUi = true)})
@kotlin.annotation.Target(allowedTargets = {AnnotationTarget.ANNOTATION_CLASS, AnnotationTarget.FUNCTION})
@Retention(RetentionPolicy.CLASS)
@kotlin.annotation.Retention(AnnotationRetention.BINARY)
public @interface k {
}