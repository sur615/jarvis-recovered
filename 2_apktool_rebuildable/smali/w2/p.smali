.class public final Lw2/p;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lw2/q;

.field public c:Lw2/e;

.field public d:Lw2/s;

.field public e:Lt2/X;

.field public synthetic f:Ljava/lang/Object;

.field public final synthetic g:Lw2/q;

.field public h:I


# direct methods
.method public constructor <init>(Lw2/q;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Lw2/p;->g:Lw2/q;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lw2/p;->f:Ljava/lang/Object;

    iget p1, p0, Lw2/p;->h:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lw2/p;->h:I

    iget-object p1, p0, Lw2/p;->g:Lw2/q;

    const/4 v0, 0x0

    invoke-static {p1, v0, p0}, Lw2/q;->i(Lw2/q;Lw2/e;Lb2/d;)V

    sget-object p1, Lc2/a;->b:Lc2/a;

    return-object p1
.end method
