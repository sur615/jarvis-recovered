.class public final synthetic Lorg/vosk/android/e;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic b:Landroid/content/Context;

.field public final synthetic c:Ljava/lang/String;

.field public final synthetic d:Ljava/lang/String;

.field public final synthetic e:Landroid/os/Handler;

.field public final synthetic f:Lorg/vosk/android/StorageService$Callback;

.field public final synthetic g:Lorg/vosk/android/StorageService$Callback;


# direct methods
.method public synthetic constructor <init>(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Handler;Lorg/vosk/android/StorageService$Callback;Lorg/vosk/android/StorageService$Callback;)V
    .locals 0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lorg/vosk/android/e;->b:Landroid/content/Context;

    iput-object p2, p0, Lorg/vosk/android/e;->c:Ljava/lang/String;

    iput-object p3, p0, Lorg/vosk/android/e;->d:Ljava/lang/String;

    iput-object p4, p0, Lorg/vosk/android/e;->e:Landroid/os/Handler;

    iput-object p5, p0, Lorg/vosk/android/e;->f:Lorg/vosk/android/StorageService$Callback;

    iput-object p6, p0, Lorg/vosk/android/e;->g:Lorg/vosk/android/StorageService$Callback;

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 6

    iget-object v3, p0, Lorg/vosk/android/e;->e:Landroid/os/Handler;

    iget-object v0, p0, Lorg/vosk/android/e;->b:Landroid/content/Context;

    iget-object v1, p0, Lorg/vosk/android/e;->c:Ljava/lang/String;

    iget-object v2, p0, Lorg/vosk/android/e;->d:Ljava/lang/String;

    iget-object v4, p0, Lorg/vosk/android/e;->f:Lorg/vosk/android/StorageService$Callback;

    iget-object v5, p0, Lorg/vosk/android/e;->g:Lorg/vosk/android/StorageService$Callback;

    invoke-static/range {v0 .. v5}, Lorg/vosk/android/StorageService;->a(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Landroid/os/Handler;Lorg/vosk/android/StorageService$Callback;Lorg/vosk/android/StorageService$Callback;)V

    return-void
.end method
