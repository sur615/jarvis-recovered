.class public final Lt/b;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final b:Lt/b;

.field public static final c:Lt/b;


# instance fields
.field public final a:Ljava/util/concurrent/CancellationException;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    sget-boolean v0, Lt/h;->d:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_0

    sput-object v1, Lt/b;->c:Lt/b;

    sput-object v1, Lt/b;->b:Lt/b;

    goto :goto_0

    :cond_0
    new-instance v0, Lt/b;

    const/4 v2, 0x0

    invoke-direct {v0, v2, v1}, Lt/b;-><init>(ZLjava/util/concurrent/CancellationException;)V

    sput-object v0, Lt/b;->c:Lt/b;

    new-instance v0, Lt/b;

    const/4 v2, 0x1

    invoke-direct {v0, v2, v1}, Lt/b;-><init>(ZLjava/util/concurrent/CancellationException;)V

    sput-object v0, Lt/b;->b:Lt/b;

    :goto_0
    return-void
.end method

.method public constructor <init>(ZLjava/util/concurrent/CancellationException;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p2, p0, Lt/b;->a:Ljava/util/concurrent/CancellationException;

    return-void
.end method
