.class public abstract Ly2/f;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:Ljava/util/List;


# direct methods
.method static constructor <clinit>()V
    .locals 3

    :try_start_0
    new-instance v0, Lu2/b;

    invoke-direct {v0}, Lu2/b;-><init>()V

    filled-new-array {v0}, [Lu2/b;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Arrays;->asList([Ljava/lang/Object;)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    const-string v1, "<this>"

    invoke-static {v1, v0}, Lkotlin/jvm/internal/i;->e(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v1, LY1/p;

    const/4 v2, 0x1

    invoke-direct {v1, v2, v0}, LY1/p;-><init>(ILjava/lang/Object;)V

    new-instance v0, Lr2/a;

    invoke-direct {v0, v1}, Lr2/a;-><init>(Lr2/g;)V

    invoke-static {v0}, Lr2/i;->v0(Lr2/g;)Ljava/util/List;

    move-result-object v0

    sput-object v0, Ly2/f;->a:Ljava/util/List;

    return-void

    :catchall_0
    move-exception v0

    new-instance v1, Ljava/util/ServiceConfigurationError;

    invoke-virtual {v0}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2, v0}, Ljava/util/ServiceConfigurationError;-><init>(Ljava/lang/String;Ljava/lang/Throwable;)V

    throw v1
.end method
