.class public final Lw2/u;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lw2/v;

.field public c:Lw2/e;

.field public d:Lw2/w;

.field public e:Lt2/X;

.field public f:Ljava/lang/Object;

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:Lw2/v;

.field public i:I


# direct methods
.method public constructor <init>(Lw2/v;Lb2/d;)V
    .locals 0

    iput-object p1, p0, Lw2/u;->h:Lw2/v;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, Lw2/u;->g:Ljava/lang/Object;

    iget p1, p0, Lw2/u;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, Lw2/u;->i:I

    iget-object p1, p0, Lw2/u;->h:Lw2/v;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lw2/v;->h(Lw2/e;Lb2/d;)Ljava/lang/Object;

    sget-object p1, Lc2/a;->b:Lc2/a;

    return-object p1
.end method
