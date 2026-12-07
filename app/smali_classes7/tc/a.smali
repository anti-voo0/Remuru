.class public interface abstract annotation Ltc/a;
.super Ljava/lang/Object;
.source "FBCBottom.java"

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
        .enum Ljava/lang/annotation/ElementType;->TYPE_USE:Ljava/lang/annotation/ElementType;,
        .enum Ljava/lang/annotation/ElementType;->TYPE_PARAMETER:Ljava/lang/annotation/ElementType;
    }
.end annotation

.annotation runtime Lnd/b0;
    value = {
        .enum Lnd/s;->NULL:Lnd/s;
    }
.end annotation

.annotation runtime Lnd/f0;
    value = {
        Ltc/d;,
        Ltc/b;
    }
.end annotation

.annotation runtime Lnd/g0;
    value = {
        .enum Lnd/i0;->EXPLICIT_LOWER_BOUND:Lnd/i0;,
        .enum Lnd/i0;->EXPLICIT_UPPER_BOUND:Lnd/i0;
    }
.end annotation
