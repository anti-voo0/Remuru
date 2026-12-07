.class public interface abstract annotation Ld1/k;
.super Ljava/lang/Object;
.source "MultiPreviews.kt"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation build Ld1/e$a;
    value = {
        .subannotation Ld1/e;
            device = "spec:width=411dp,height=891dp"
            name = "Phone"
            showSystemUi = true
        .end subannotation,
        .subannotation Ld1/e;
            device = "spec:width=411dp,height=891dp,orientation=landscape,dpi=420"
            name = "Phone - Landscape"
            showSystemUi = true
        .end subannotation,
        .subannotation Ld1/e;
            device = "spec:width=673dp,height=841dp"
            name = "Unfolded Foldable"
            showSystemUi = true
        .end subannotation,
        .subannotation Ld1/e;
            device = "spec:width=1280dp,height=800dp,dpi=240,orientation=portrait"
            name = "Tablet"
            showSystemUi = true
        .end subannotation,
        .subannotation Ld1/e;
            device = "spec:width=1280dp,height=800dp,dpi=240"
            name = "Tablet - Landscape"
            showSystemUi = true
        .end subannotation,
        .subannotation Ld1/e;
            device = "spec:width=1920dp,height=1080dp,dpi=160"
            name = "Desktop"
            showSystemUi = true
        .end subannotation
    }
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->CLASS:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->METHOD:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->ANNOTATION_TYPE:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0002\u0008\u0003\u0008\u0087\u0002\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\u0008\u0002\u0010\u0003\u00a8\u0006\u0004"
    }
    d2 = {
        "Ld1/k;",
        "",
        "<init>",
        "()V",
        "ui-tooling-preview"
    }
    k = 0x1
    mv = {
        0x2,
        0x1,
        0x0
    }
    xi = 0x30
.end annotation

.annotation runtime Lkotlin/annotation/Retention;
    value = .enum Lkotlin/annotation/AnnotationRetention;->BINARY:Lkotlin/annotation/AnnotationRetention;
.end annotation

.annotation runtime Lkotlin/annotation/Target;
    allowedTargets = {
        .enum Lkotlin/annotation/AnnotationTarget;->ANNOTATION_CLASS:Lkotlin/annotation/AnnotationTarget;,
        .enum Lkotlin/annotation/AnnotationTarget;->FUNCTION:Lkotlin/annotation/AnnotationTarget;
    }
.end annotation
