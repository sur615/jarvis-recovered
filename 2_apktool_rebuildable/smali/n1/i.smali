.class public final Ln1/i;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Ln1/i;

.field public static final c:Ln1/i;


# instance fields
.field public final a:Ln1/h;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    new-instance v0, Ln1/i;

    new-instance v1, Lj0/d;

    const/4 v2, 0x4

    invoke-direct {v1, v2}, Lj0/d;-><init>(I)V

    invoke-direct {v0, v1}, Ln1/i;-><init>(Lj0/d;)V

    sput-object v0, Ln1/i;->b:Ln1/i;

    new-instance v0, Ln1/i;

    new-instance v1, Lj0/d;

    const/16 v2, 0x8

    invoke-direct {v1, v2}, Lj0/d;-><init>(I)V

    invoke-direct {v0, v1}, Ln1/i;-><init>(Lj0/d;)V

    sput-object v0, Ln1/i;->c:Ln1/i;

    new-instance v0, Ln1/i;

    new-instance v1, Lj0/d;

    const/16 v2, 0xa

    invoke-direct {v1, v2}, Lj0/d;-><init>(I)V

    invoke-direct {v0, v1}, Ln1/i;-><init>(Lj0/d;)V

    new-instance v0, Ln1/i;

    new-instance v1, Lj0/d;

    const/16 v2, 0x9

    invoke-direct {v1, v2}, Lj0/d;-><init>(I)V

    invoke-direct {v0, v1}, Ln1/i;-><init>(Lj0/d;)V

    new-instance v0, Ln1/i;

    new-instance v1, Lj0/d;

    const/4 v2, 0x5

    invoke-direct {v1, v2}, Lj0/d;-><init>(I)V

    invoke-direct {v0, v1}, Ln1/i;-><init>(Lj0/d;)V

    new-instance v0, Ln1/i;

    new-instance v1, Lj0/d;

    const/4 v2, 0x7

    invoke-direct {v1, v2}, Lj0/d;-><init>(I)V

    invoke-direct {v0, v1}, Ln1/i;-><init>(Lj0/d;)V

    new-instance v0, Ln1/i;

    new-instance v1, Lj0/d;

    const/4 v2, 0x6

    invoke-direct {v1, v2}, Lj0/d;-><init>(I)V

    invoke-direct {v0, v1}, Ln1/i;-><init>(Lj0/d;)V

    return-void
.end method

.method public constructor <init>(Lj0/d;)V
    .locals 2

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-object v0, Le1/a;->b:Ljava/util/concurrent/atomic/AtomicBoolean;

    invoke-virtual {v0}, Ljava/util/concurrent/atomic/AtomicBoolean;->get()Z

    move-result v0

    if-eqz v0, :cond_0

    new-instance v0, Ln1/h;

    const/4 v1, 0x2

    invoke-direct {v0, p1, v1}, Ln1/h;-><init>(Lj0/d;I)V

    iput-object v0, p0, Ln1/i;->a:Ln1/h;

    goto :goto_0

    :cond_0
    const-string v0, "java.vendor"

    invoke-static {v0}, Ljava/lang/System;->getProperty(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "The Android Project"

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, Ln1/h;

    const/4 v1, 0x0

    invoke-direct {v0, p1, v1}, Ln1/h;-><init>(Lj0/d;I)V

    iput-object v0, p0, Ln1/i;->a:Ln1/h;

    goto :goto_0

    :cond_1
    new-instance v0, Ln1/h;

    const/4 v1, 0x1

    invoke-direct {v0, p1, v1}, Ln1/h;-><init>(Lj0/d;I)V

    iput-object v0, p0, Ln1/i;->a:Ln1/h;

    :goto_0
    return-void
.end method
