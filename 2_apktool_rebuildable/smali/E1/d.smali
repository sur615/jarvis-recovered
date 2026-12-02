.class public final LE1/d;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:LE1/e;

.field public c:Ljava/util/List;

.field public d:Ljava/util/Iterator;

.field public e:I

.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LE1/e;

.field public i:I


# direct methods
.method public constructor <init>(LE1/e;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LE1/d;->h:LE1/e;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LE1/d;->g:Ljava/lang/Object;

    iget p1, p0, LE1/d;->i:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LE1/d;->i:I

    iget-object p1, p0, LE1/d;->h:LE1/e;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, LE1/e;->g(Ljava/util/List;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
