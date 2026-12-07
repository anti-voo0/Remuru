.class public interface abstract annotation Lvc/d;
.super Ljava/lang/Object;
.source "GuardedBy.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation system Ldalvik/annotation/AnnotationDefault;
    value = .subannotation Lvc/d;
        value = {}
    .end subannotation
.end annotation

.annotation runtime Ljava/lang/annotation/Documented;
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
    typeKinds = {
        .enum Lnd/h0;->BOOLEAN:Lnd/h0;,
        .enum Lnd/h0;->BYTE:Lnd/h0;,
        .enum Lnd/h0;->CHAR:Lnd/h0;,
        .enum Lnd/h0;->DOUBLE:Lnd/h0;,
        .enum Lnd/h0;->FLOAT:Lnd/h0;,
        .enum Lnd/h0;->INT:Lnd/h0;,
        .enum Lnd/h0;->LONG:Lnd/h0;,
        .enum Lnd/h0;->SHORT:Lnd/h0;
    }
    types = {
        Ljava/lang/String;,
        Ljava/lang/Void;
    }
    value = {
        .enum Lnd/i0;->EXCEPTION_PARAMETER:Lnd/i0;,
        .enum Lnd/i0;->UPPER_BOUND:Lnd/i0;
    }
.end annotation

.annotation runtime Lnd/f0;
    value = {
        Lvc/f;
    }
.end annotation

.annotation runtime Lnd/h;
.end annotation

.annotation runtime Lnd/k0;
    typeKinds = {
        .enum Lnd/h0;->BOOLEAN:Lnd/h0;,
        .enum Lnd/h0;->BYTE:Lnd/h0;,
        .enum Lnd/h0;->CHAR:Lnd/h0;,
        .enum Lnd/h0;->DOUBLE:Lnd/h0;,
        .enum Lnd/h0;->FLOAT:Lnd/h0;,
        .enum Lnd/h0;->INT:Lnd/h0;,
        .enum Lnd/h0;->LONG:Lnd/h0;,
        .enum Lnd/h0;->SHORT:Lnd/h0;
    }
    types = {
        Ljava/lang/String;
    }
.end annotation


# virtual methods
.method public abstract value()[Ljava/lang/String;
    .annotation runtime Lnd/r;
    .end annotation
.end method
