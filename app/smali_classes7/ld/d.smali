.class public interface abstract annotation Lld/d;
.super Ljava/lang/Object;
.source "BottomVal.java"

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

.annotation runtime Lnd/f0;
    value = {
        Lld/a;,
        Lld/c;,
        Lld/f;,
        Lld/m;,
        Lld/s;,
        Lld/n;,
        Lld/e;,
        Lld/b;,
        Lld/i;,
        Lld/l;,
        Lld/j;,
        Lld/k;
    }
.end annotation

.annotation runtime Lnd/g0;
    value = {
        .enum Lnd/i0;->EXPLICIT_LOWER_BOUND:Lnd/i0;,
        .enum Lnd/i0;->EXPLICIT_UPPER_BOUND:Lnd/i0;
    }
.end annotation

.annotation runtime Lnd/q;
.end annotation
