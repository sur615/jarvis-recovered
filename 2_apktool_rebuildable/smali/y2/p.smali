.class public final Ly2/p;
.super Lkotlin/jvm/internal/j;
.source "SourceFile"

# interfaces
.implements Lk2/l;


# instance fields
.field public final synthetic b:Lk2/l;

.field public final synthetic c:Ljava/lang/Object;

.field public final synthetic d:Lb2/i;


# direct methods
.method public constructor <init>(Lk2/l;Ljava/lang/Object;Lb2/i;)V
    .locals 0

    iput-object p1, p0, Ly2/p;->b:Lk2/l;

    iput-object p2, p0, Ly2/p;->c:Ljava/lang/Object;

    iput-object p3, p0, Ly2/p;->d:Lb2/i;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 2

    check-cast p1, Ljava/lang/Throwable;

    const/4 p1, 0x0

    iget-object v0, p0, Ly2/p;->b:Lk2/l;

    iget-object v1, p0, Ly2/p;->c:Ljava/lang/Object;

    invoke-static {v0, v1, p1}, Ly2/a;->a(Lk2/l;Ljava/lang/Object;LX1/b;)LX1/b;

    move-result-object p1

    if-eqz p1, :cond_0

    iget-object v0, p0, Ly2/p;->d:Lb2/i;

    invoke-static {v0, p1}, Lt2/v;->m(Lb2/i;Ljava/lang/Throwable;)V

    :cond_0
    sget-object p1, LX1/j;->a:LX1/j;

    return-object p1
.end method
