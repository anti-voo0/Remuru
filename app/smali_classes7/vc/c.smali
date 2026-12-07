.class public interface abstract annotation Lvc/c;
.super Ljava/lang/Object;
.source "GuardSatisfied.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lvc/c;
        value = -0x1
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE_USE:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lnd/f0;
    value = {
        Lvc/f;
    }
.end annotation

.annotation runtime Lnd/g0;
    value = {
        .enum Lnd/i0;->RECEIVER:Lnd/i0;,
        .enum Lnd/i0;->PARAMETER:Lnd/i0;,
        .enum Lnd/i0;->RETURN:Lnd/i0;
    }
.end annotation


# virtual methods
.method public abstract value()I
.end method
