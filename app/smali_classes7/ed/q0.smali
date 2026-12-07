.class public interface abstract annotation Led/q0;
.super Ljava/lang/Object;
.source "mm.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Led/u;
    prefix = .enum Led/o;->milli:Led/o;
    quantity = Led/k0;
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

.annotation runtime Lnd/f0;
    value = {
        Led/i;
    }
.end annotation
