.class public interface abstract annotation Lfd/b;
.super Ljava/lang/Object;
.source "MaybeAliased.java"

# interfaces
.implements Ljava/lang/annotation/Annotation;


# annotations
.annotation runtime Ljava/lang/annotation/Documented;
.end annotation

.annotation runtime Ljava/lang/annotation/Retention;
    value = .enum Ljava/lang/annotation/RetentionPolicy;->RUNTIME:Ljava/lang/annotation/RetentionPolicy;
.end annotation

.annotation runtime Ljava/lang/annotation/Target;
    value = {
        .enum Ljava/lang/annotation/ElementType;->TYPE_PARAMETER:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->TYPE_USE:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lnd/e;
    types = {
        Ljava/lang/Void;
    }
    value = {
        .enum Lnd/i0;->UPPER_BOUND:Lnd/i0;,
        .enum Lnd/i0;->LOWER_BOUND:Lnd/i0;
    }
.end annotation

.annotation runtime Lnd/f0;
    value = {}
.end annotation

.annotation runtime Lnd/h;
.end annotation
