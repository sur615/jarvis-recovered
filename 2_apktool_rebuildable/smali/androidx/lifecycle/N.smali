.class public final Landroidx/lifecycle/N;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Landroidx/lifecycle/t;


# instance fields
.field public final synthetic b:Landroidx/lifecycle/n;

.field public final synthetic c:Lkotlin/jvm/internal/t;

.field public final synthetic d:Lt2/t;

.field public final synthetic e:Landroidx/lifecycle/n;

.field public final synthetic f:Lt2/g;

.field public final synthetic g:LB2/d;

.field public final synthetic h:Ld2/h;


# direct methods
.method public constructor <init>(Landroidx/lifecycle/n;Lkotlin/jvm/internal/t;Lt2/t;Landroidx/lifecycle/n;Lt2/g;LB2/d;Lk2/p;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Landroidx/lifecycle/N;->b:Landroidx/lifecycle/n;

    iput-object p2, p0, Landroidx/lifecycle/N;->c:Lkotlin/jvm/internal/t;

    iput-object p3, p0, Landroidx/lifecycle/N;->d:Lt2/t;

    iput-object p4, p0, Landroidx/lifecycle/N;->e:Landroidx/lifecycle/n;

    iput-object p5, p0, Landroidx/lifecycle/N;->f:Lt2/g;

    iput-object p6, p0, Landroidx/lifecycle/N;->g:LB2/d;

    check-cast p7, Ld2/h;

    iput-object p7, p0, Landroidx/lifecycle/N;->h:Ld2/h;

    return-void
.end method


# virtual methods
.method public final a(Landroidx/lifecycle/v;Landroidx/lifecycle/n;)V
    .locals 3

    iget-object p1, p0, Landroidx/lifecycle/N;->c:Lkotlin/jvm/internal/t;

    iget-object v0, p0, Landroidx/lifecycle/N;->b:Landroidx/lifecycle/n;

    const/4 v1, 0x0

    if-ne p2, v0, :cond_0

    new-instance p2, Landroidx/lifecycle/M;

    iget-object v0, p0, Landroidx/lifecycle/N;->g:LB2/d;

    iget-object v2, p0, Landroidx/lifecycle/N;->h:Ld2/h;

    invoke-direct {p2, v0, v2, v1}, Landroidx/lifecycle/M;-><init>(LB2/d;Lk2/p;Lb2/d;)V

    const/4 v0, 0x3

    iget-object v2, p0, Landroidx/lifecycle/N;->d:Lt2/t;

    invoke-static {v2, v1, v1, p2, v0}, Lt2/v;->q(Lt2/t;Lb2/f;Lt2/u;Lk2/p;I)Lt2/m0;

    move-result-object p2

    iput-object p2, p1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    return-void

    :cond_0
    iget-object v0, p0, Landroidx/lifecycle/N;->e:Landroidx/lifecycle/n;

    if-ne p2, v0, :cond_2

    iget-object v0, p1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    check-cast v0, Lt2/X;

    if-eqz v0, :cond_1

    invoke-interface {v0, v1}, Lt2/X;->a(Ljava/util/concurrent/CancellationException;)V

    :cond_1
    iput-object v1, p1, Lkotlin/jvm/internal/t;->b:Ljava/lang/Object;

    :cond_2
    sget-object p1, Landroidx/lifecycle/n;->ON_DESTROY:Landroidx/lifecycle/n;

    if-ne p2, p1, :cond_3

    sget-object p1, LX1/j;->a:LX1/j;

    iget-object p2, p0, Landroidx/lifecycle/N;->f:Lt2/g;

    invoke-virtual {p2, p1}, Lt2/g;->resumeWith(Ljava/lang/Object;)V

    :cond_3
    return-void
.end method
