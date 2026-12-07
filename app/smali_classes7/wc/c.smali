.class public interface abstract annotation Lwc/c;
.super Ljava/lang/Object;
.source "MustCall.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lwc/c;
        value = {}
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE_USE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->TYPE_PARAMETER:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lnd/e;
    value = {
        .enum Lnd/i0;->EXCEPTION_PARAMETER:Lnd/i0;,
        .enum Lnd/i0;->UPPER_BOUND:Lnd/i0;
    }
.end annotation

.annotation runtime Lnd/f0;
    value = {
        Lwc/e;
    }
.end annotation

.annotation runtime Lnd/h;
.end annotation


# virtual methods
.method public abstract value()[Ljava/lang/String;
.end method
