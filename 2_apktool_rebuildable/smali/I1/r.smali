.class public final LI1/r;
.super Ld2/c;
.source "SourceFile"


# instance fields
.field public b:Lh1/o;

.field public c:Ljava/lang/String;

.field public d:Ljava/lang/String;

.field public synthetic e:Ljava/lang/Object;

.field public final synthetic f:Lh1/o;

.field public g:I


# direct methods
.method public constructor <init>(Lh1/o;Ld2/c;)V
    .locals 0

    iput-object p1, p0, LI1/r;->f:Lh1/o;

    invoke-direct {p0, p2}, Ld2/c;-><init>(Lb2/d;)V

    return-void
.end method


# virtual methods
.method public final invokeSuspend(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    iput-object p1, p0, LI1/r;->e:Ljava/lang/Object;

    iget p1, p0, LI1/r;->g:I

    const/high16 v0, -0x80000000

    or-int/2addr p1, v0

    iput p1, p0, LI1/r;->g:I

    iget-object p1, p0, LI1/r;->f:Lh1/o;

    const/4 v0, 0x0

    invoke-virtual {p1, v0, p0}, Lh1/o;->m(Ljava/lang/String;Ld2/c;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method
