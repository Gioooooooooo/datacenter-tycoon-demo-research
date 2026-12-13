# Native executable: static analysis evidence

- File size: 177,851,136 bytes
- Machine: `0x8664` (AMD64 expected `0x8664`)
- COFF timestamp: `1735115874`
- Optional-header magic: `0x020B`
- Image base: `0x140000000`
- Entry point RVA: `0x7B89A20`
- Section count: 9

## Sections

| Section | Virtual size | Raw size | Entropy |
|---|---:|---:|---:|
| `.text` | 130,835,804 | 130,835,968 | 6.657 |
| `.rdata` | 35,335,056 | 35,335,168 | 5.127 |
| `.data` | 6,158,292 | 2,075,648 | 3.909 |
| `.pdata` | 6,492,900 | 6,493,184 | 7.219 |
| `.msvcjmc` | 8 | 512 | 0.116 |
| `.rodata` | 1,984 | 2,048 | 4.123 |
| `_RDATA` | 383,248 | 383,488 | 5.773 |
| `.rsrc` | 26,928 | 27,136 | 7.831 |
| `.reloc` | 2,686,592 | 2,686,976 | 5.469 |

## Imported DLLs

### `dxgi.dll`
CreateDXGIFactory2, CreateDXGIFactory1, CreateDXGIFactory
### `DSOUND.dll`
ordinal_11, ordinal_12, ordinal_1, ordinal_3, ordinal_6, ordinal_8
### `WS2_32.dll`
inet_addr, inet_pton, getnameinfo, freeaddrinfo, getaddrinfo, WSAIoctl, WSAGetLastError, WSACleanup, WSAStartup, gethostname, socket, shutdown, setsockopt, sendto, send, select, WSAPoll, recv, ntohs, ntohl, WSACloseEvent, htons, htonl, getsockopt, WSACreateEvent, WSAEnumNetworkEvents, WSAEventSelect, WSAResetEvent, WSASetEvent, __WSAFDIsSet, accept, bind, closesocket, WSAWaitForMultipleEvents, InetNtopW, WSASetLastError, recvfrom, connect, ioctlsocket, getpeername, getsockname, listen
### `WINMM.dll`
waveOutGetNumDevs, timeBeginPeriod, timeEndPeriod
### `KERNEL32.dll`
GetFinalPathNameByHandleW, GetLongPathNameW, RemoveDirectoryW, SetEndOfFile, SetFileAttributesW, SetFilePointer, SetFileTime, GetTempPathW, OutputDebugStringW, CloseHandle, GetHandleInformation, RaiseException, SetUnhandledExceptionFilter, SetLastError, SetThreadErrorMode, PeekNamedPipe, QueryPerformanceFrequency, SetEvent, ResetEvent, ReleaseSemaphore, ReleaseMutex, WaitForSingleObject, CreateMutexW, CreateEventW, Sleep, WaitForMultipleObjects, CreateSemaphoreW, GetCurrentProcessId, ExitProcess, TerminateProcess, GetExitCodeProcess, SwitchToThread, CreateThread, GetCurrentThread, OpenThread, SetThreadPriority, SuspendThread, ResumeThread, CreateProcessW, GetProcessId, FlushProcessWriteBuffers, InitializeProcThreadAttributeList, DeleteProcThreadAttributeList, UpdateProcThreadAttribute, GetThreadContext, OpenProcess, GetCurrentProcessorNumber, GlobalMemoryStatusEx, GetSystemInfo, GetVersionExW, GetLogicalProcessorInformationEx, GetNativeSystemInfo, VirtualAlloc, VirtualProtect, VirtualFree, CreateFileMappingW, MapViewOfFile, UnmapViewOfFile, CreateMemoryResourceNotification, QueryMemoryResourceNotification, IsProcessInJob, QueryInformationJobObject, FreeLibrary, GetModuleFileNameW, GetModuleHandleW, GetModuleHandleExW, GetProcAddress, LoadResource, LockResource, SizeofResource, FindResourceW, LoadLibraryW, GlobalAlloc, GlobalUnlock, GlobalLock, SetProcessAffinityMask, SetThreadAffinityMask, FormatMessageW, QueryFullProcessImageNameW, GetPrivateProfileIntW, GetPrivateProfileStringW, WritePrivateProfileStringW, SetDllDirectoryW, GetDllDirectoryW, ReOpenFile, MoveFileW, GetComputerNameW, VerifyVersionInfoW, FileTimeToSystemTime, SystemTimeToFileTime
### `USER32.dll`
GetForegroundWindow, GetDC, GetDCEx, ReleaseDC, SetDlgItemTextW, OpenClipboard, CloseClipboard, SetClipboardData, EmptyClipboard, LoadAcceleratorsW, DestroyAcceleratorTable, TranslateAcceleratorW, GetSystemMetrics, DrawTextW, SetForegroundWindow, AllowSetForegroundWindow, BeginPaint, EndPaint, InvalidateRect, SetWindowTextW, LoadCursorW, LoadCursorFromFileW, LoadIconW, LoadImageW, DrawIconEx, CreateIconIndirect, MonitorFromPoint, GetKeyboardLayoutNameA, ChangeDisplaySettingsW, SetActiveWindow, UpdateWindow, DrawStateW, InsertMenuItemW, SetWindowRgn, DeleteMenu, EnumChildWindows, CreatePopupMenu, ChangeDisplaySettingsExW, IsWindowEnabled, RedrawWindow, GetWindowTextW, GetWindowTextLengthW, ShowCursor, SetCursorPos, SetCursor, MapWindowPoints, GetClientRect, GetWindowRect, ScreenToClient, GetSysColorBrush, FillRect, GetWindowLongW, SetWindowLongW, GetWindowLongPtrW, EnableWindow, MsgWaitForMultipleObjects, RegisterTouchWindow, SendInput, GetFocus, GetActiveWindow, SetFocus, AddClipboardFormatListener, GetClipboardData, GetDlgItemTextW, IsZoomed, SetWindowPlacement, GetWindowPlacement, MoveWindow, FlashWindowEx, SetLayeredWindowAttributes, PrintWindow, IsWindow, RegisterClassExW, GetDlgItem, TrackMouseEvent, GetKeyboardLayout, GetKeyboardLayoutList, ActivateKeyboardLayout, GetRawInputDeviceList, RegisterRawInputDevices, ClipCursor, GetSysColor, PtInRect, GetClassLongPtrW, TrackPopupMenu, GetParent, SetWindowLongPtrW, GetTopWindow, GetWindowThreadProcessId, EnableMenuItem
### `GDI32.dll`
PtInRegion, Rectangle, RoundRect, SetBkColor, SetTextColor, SetTextAlign, CreateDIBSection, LineTo, GetStockObject, GetPixel, GetDIBits, GetDeviceCaps, DeleteObject, GetObjectW, MoveToEx, TextOutW, ExtTextOutW, Polygon, ChoosePixelFormat, SetPixelFormat, SwapBuffers, CreateSolidBrush, CreateRoundRectRgn, CreateRectRgn, CreatePen, CreateFontW, CreateCompatibleDC, DeleteDC, GetTextExtentPoint32W, SelectObject, SetBkMode, CombineRgn, CreateBitmap, CreateCompatibleBitmap, CreateFontIndirectW
### `ADVAPI32.dll`
CryptDestroyHash, CryptEnumProvidersW, CryptSignHashW, CryptCreateHash, CryptDecrypt, CryptExportKey, CryptGetUserKey, CryptGetProvParam, CryptSetHashParam, CryptDestroyKey, CryptReleaseContext, CryptAcquireContextW, NotifyServiceStatusChangeW, QueryServiceStatusEx, OpenServiceW, OpenSCManagerW, CloseServiceHandle, AllocateLocallyUniqueId, LookupPrivilegeValueW, AdjustTokenPrivileges, OpenProcessToken, RegSetValueExW, RegQueryValueExW, RegOpenKeyExW, RegEnumValueW, RegEnumKeyExW, RegDeleteValueW, RegDeleteKeyW, RegCreateKeyExW, RegCloseKey, GetUserNameW, ReportEventW, RegisterEventSourceW, DeregisterEventSource
### `SHELL32.dll`
SHGetFolderPathW, ShellExecuteExW, ShellExecuteW, SHGetKnownFolderPath, CommandLineToArgvW
### `ole32.dll`
RevokeDragDrop, RegisterDragDrop, CoInitialize, OleUninitialize, OleInitialize, ReleaseStgMedium, CoTaskMemFree, CoCreateGuid, StringFromGUID2, CoCreateInstance, CoInitializeEx, CoUninitialize, IIDFromString, PropVariantClear, PropVariantCopy
### `OLEAUT32.dll`
VariantCopy, SafeArrayCreateVector, SafeArrayPutElement, SysFreeString, SysAllocString
### `IPHLPAPI.DLL`
if_nametoindex, IcmpSendEcho, IcmpCloseHandle, IcmpCreateFile, GetAdaptersAddresses, ConvertInterfaceGuidToLuid, ConvertInterfaceLuidToIndex, GetAdaptersInfo, GetIfEntry
### `SETUPAPI.dll`
SetupDiGetClassDevsW, SetupDiDestroyDeviceInfoList, SetupDiGetDevicePropertyW, SetupDiGetClassDevsExW, SetupDiOpenDevRegKey, SetupDiEnumDeviceInfo
### `api-ms-win-core-synch-l1-2-0.dll`
WakeByAddressSingle, WaitOnAddress
### `dwmapi.dll`
DwmGetCompositionTimingInfo, DwmSetWindowAttribute, DwmIsCompositionEnabled, DwmFlush
### `IMM32.dll`
ImmSetCandidateWindow, ImmSetCompositionWindow, ImmNotifyIME, ImmGetCompositionStringW, ImmAssociateContext, ImmReleaseContext, ImmGetContext, ImmDestroyContext, ImmCreateContext, ImmGetProperty, ImmGetIMEFileNameW, ImmGetDescriptionW
### `CRYPT32.dll`
CertOpenSystemStoreA, CertGetIntendedKeyUsage, CertGetEnhancedKeyUsage, CertGetCertificateContextProperty, CertFreeCertificateContext, CertDuplicateCertificateContext, CertFindCertificateInStore, CertOpenStore, CertOpenSystemStoreW, CertCloseStore, CertEnumCertificatesInStore, CertGetNameStringW
### `UIAutomationCore.DLL`
UiaClientsAreListening, UiaRaiseAutomationPropertyChangedEvent, UiaRaiseAutomationEvent, UiaReturnRawElementProvider, UiaHostProviderFromHwnd
### `api-ms-win-shcore-scaling-l1-1-1.dll`
GetProcessDpiAwareness, GetDpiForMonitor, SetProcessDpiAwareness
### `WINHTTP.dll`
WinHttpGetDefaultProxyConfiguration, WinHttpGetIEProxyConfigForCurrentUser
### `OPENGL32.dll`
wglGetProcAddress, wglCreateContext, wglDeleteContext, wglGetCurrentContext, wglGetCurrentDC, wglMakeCurrent
### `MSVCP140.dll`
?sputc@?$basic_streambuf@DU?$char_traits@D@std@@@std@@QEAAHD@Z, ?getloc@?$basic_streambuf@DU?$char_traits@D@std@@@std@@QEBA?AVlocale@2@XZ, ??1?$basic_streambuf@DU?$char_traits@D@std@@@std@@UEAA@XZ, ??0?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEAA@XZ, ?_Getcat@?$codecvt@DDU_Mbstatet@@@std@@SA_KPEAPEBVfacet@locale@2@PEBV42@@Z, ?unshift@?$codecvt@DDU_Mbstatet@@@std@@QEBAHAEAU_Mbstatet@@PEAD1AEAPEAD@Z, ?out@?$codecvt@DDU_Mbstatet@@@std@@QEBAHAEAU_Mbstatet@@PEBD1AEAPEBDPEAD3AEAPEAD@Z, ?in@?$codecvt@DDU_Mbstatet@@@std@@QEBAHAEAU_Mbstatet@@PEBD1AEAPEBDPEAD3AEAPEAD@Z, ?always_noconv@codecvt_base@std@@QEBA_NXZ, ?_Getgloballocale@locale@std@@CAPEAV_Locimp@12@XZ, ?_Xout_of_range@std@@YAXPEBD@Z, ??1_Lockit@std@@QEAA@XZ, ??0_Lockit@std@@QEAA@H@Z, ?_Xbad_alloc@std@@YAXXZ, ?_Raise_handler@std@@3P6AXAEBVexception@stdext@@@ZEA, ?_Xlength_error@std@@YAXPEBD@Z, ?_Pninc@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEAAPEADXZ, ?_Init@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEAAXXZ, ?xsgetn@?$basic_streambuf@DU?$char_traits@D@std@@@std@@MEAA_JPEAD_J@Z, ?xsputn@?$basic_streambuf@DU?$char_traits@D@std@@@std@@MEAA_JPEBD_J@Z, ??1?$basic_ios@DU?$char_traits@D@std@@@std@@UEAA@XZ, ?setstate@?$basic_ios@DU?$char_traits@D@std@@@std@@QEAAXH_N@Z, ?widen@?$basic_ios@DU?$char_traits@D@std@@@std@@QEBADD@Z, ??0?$basic_ios@DU?$char_traits@D@std@@@std@@IEAA@XZ, ??0?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAA@PEAV?$basic_streambuf@DU?$char_traits@D@std@@@1@_N@Z, ??1?$basic_ostream@DU?$char_traits@D@std@@@std@@UEAA@XZ, ?_Osfx@?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAXXZ, ??6?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAAEAV01@P6AAEAV01@AEAV01@@Z@Z, ??6?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAAEAV01@H@Z, ?put@?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAAEAV12@D@Z, ?flush@?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAAEAV12@XZ, ?showmanyc@?$basic_streambuf@DU?$char_traits@D@std@@@std@@MEAA_JXZ, ?_Id_cnt@id@locale@std@@0HA, ?id@?$codecvt@DDU_Mbstatet@@@std@@2V0locale@2@A, ?_Random_device@std@@YAIXZ, _Thrd_join, _Thrd_id, _Cnd_do_broadcast_at_thread_exit, ?_Throw_Cpp_error@std@@YAXH@Z, ?uncaught_exceptions@std@@YAHXZ, ?good@ios_base@std@@QEBA_NXZ, ?flags@ios_base@std@@QEBAHXZ, ?width@ios_base@std@@QEBA_JXZ, ?width@ios_base@std@@QEAA_J_J@Z, ?eback@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEBAPEADXZ, ?gptr@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEBAPEADXZ, ?pbase@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEBAPEADXZ, ?pptr@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEBAPEADXZ, ?egptr@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEBAPEADXZ, ?gbump@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEAAXH@Z, ?setg@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEAAXPEAD00@Z, ?epptr@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEBAPEADXZ, _Unlock_shared_ptr_spin_lock, ?setp@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEAAXPEAD0@Z, ?sputn@?$basic_streambuf@DU?$char_traits@D@std@@@std@@QEAA_JPEBD_J@Z, ?tie@?$basic_ios@DU?$char_traits@D@std@@@std@@QEBAPEAV?$basic_ostream@DU?$char_traits@D@std@@@2@XZ, ?rdbuf@?$basic_ios@DU?$char_traits@D@std@@@std@@QEBAPEAV?$basic_streambuf@DU?$char_traits@D@std@@@2@XZ, ?fill@?$basic_ios@DU?$char_traits@D@std@@@std@@QEBADXZ, ??6?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAAEAV01@I@Z, ?_Unlock@?$basic_streambuf@DU?$char_traits@D@std@@@std@@UEAAXXZ, ?_Lock@?$basic_streambuf@DU?$char_traits@D@std@@@std@@UEAAXXZ, ?sync@?$basic_streambuf@DU?$char_traits@D@std@@@std@@MEAAHXZ, ?imbue@?$basic_streambuf@DU?$char_traits@D@std@@@std@@MEAAXAEBVlocale@2@@Z, ?setbuf@?$basic_streambuf@DU?$char_traits@D@std@@@std@@MEAAPEAV12@PEAD_J@Z, ?uflow@?$basic_streambuf@DU?$char_traits@D@std@@@std@@MEAAHXZ, ??6?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAAEAV01@_K@Z, _Cnd_wait, ?_Fiopen@std@@YAPEAU_iobuf@@PEB_WHH@Z, ?seekp@?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAAEAV12@V?$fpos@U_Mbstatet@@@2@@Z, ??0?$basic_iostream@DU?$char_traits@D@std@@@std@@QEAA@PEAV?$basic_streambuf@DU?$char_traits@D@std@@@1@@Z, ??1?$basic_iostream@DU?$char_traits@D@std@@@std@@UEAA@XZ, _Mtx_init_in_situ, _Mtx_destroy_in_situ, _Cnd_init_in_situ, _Cnd_destroy_in_situ, _Cnd_broadcast, ?_Throw_C_error@std@@YAXH@Z, ?_Syserror_map@std@@YAPEBDH@Z, ?_Winerror_map@std@@YAHH@Z, ??7ios_base@std@@QEBA_NXZ, ?tellp@?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAA?AV?$fpos@U_Mbstatet@@@2@XZ, ?cerr@std@@3V?$basic_ostream@DU?$char_traits@D@std@@@1@A, ?_Xbad_function_call@std@@YAXXZ, _Mtx_lock, _Mtx_unlock, ?write@?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAAEAV12@PEBD_J@Z, ??6?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAAEAV01@_J@Z, ??_D?$basic_ostream@DU?$char_traits@D@std@@@std@@QEAAXXZ, ?setp@?$basic_streambuf@DU?$char_traits@D@std@@@std@@IEAAXPEAD00@Z, _Thrd_yield
### `VERSION.dll`
VerQueryValueW, GetFileVersionInfoW, GetFileVersionInfoSizeW
### `tbs.dll`
Tbsi_GetDeviceInfo
### `bcrypt.dll`
BCryptGenRandom
### `UxTheme.dll`
SetWindowTheme
### `VCRUNTIME140.dll`
memmove, memset, _purecall, strstr, wcsstr, strchr, strrchr, wcschr, memcmp, wcsrchr, _set_purecall_handler, __C_specific_handler, memcpy, __std_terminate, __std_exception_copy, __std_exception_destroy, longjmp, _CxxThrowException, __RTDynamicCast, __CxxFrameHandler3, __RTtypeid, __std_type_info_compare, __std_type_info_name, __intrinsic_setjmp, __current_exception, __current_exception_context, memchr
### `VCRUNTIME140_1.dll`
__CxxFrameHandler4
### `api-ms-win-crt-heap-l1-1-0.dll`
_heapchk, calloc, _get_heap_handle, _aligned_realloc, _aligned_malloc, _aligned_free, free, realloc, _set_new_mode, malloc
### `api-ms-win-crt-convert-l1-1-0.dll`
strtoll, mbstowcs, _strtoui64, _strtoi64, strtoul, wcstombs, _wcstoui64, _wtoi64, wcstod, wcstol, _wcstoi64, _wtof, strtol, atoi, atof, strtod, wcstoul, _wtoi
### `api-ms-win-crt-math-l1-1-0.dll`
log10, floorf, atan2, fmod, hypot, sqrt, sqrtf, copysign, ceilf, tgamma, ceil, modf, exp2, truncf, log, floor, log2f, log2, ldexp, logbf, modff, _finite, acos, acosf, asin, asinf, cos, cosf, sin, sinf, roundf, _dsign, log10f, _dtest, atan, nextafterf, _fdopen, atanf, _isnan, sinhf, __setusermatherr, powf, exp, round, logf, expf, copysignf, _dclass, _fdclass, fmodf, tan, trunc, tanf, pow, atan2f
### `api-ms-win-crt-string-l1-1-0.dll`
wcscpy_s, strcpy_s, strcat_s, _strdup, _strnicmp, _stricmp, iswspace, isupper, iswupper, isalpha, isdigit, isspace, isprint, strncmp, strspn, strcmp, strcspn, strncpy_s, iswprint, strcpy, wcslen, strncat, toupper, wcsncmp, iswlower, iswxdigit, iswalnum, iswalpha, wcscpy, strnlen, strpbrk, strncpy, wcsncpy, strlen, _wcsnicmp, _wcsicmp, wcsnlen, wcscmp, iswdigit
### `api-ms-win-crt-utility-l1-1-0.dll`
qsort, div, srand, rand, bsearch
### `api-ms-win-crt-runtime-l1-1-0.dll`
_getpid, _seh_filter_exe, _set_app_type, terminate, _cexit, strerror, _wassert, _crt_atexit, _register_onexit_function, _initialize_onexit_table, _initialize_narrow_environment, _get_narrow_winmain_command_line, _initterm, _configure_narrow_argv, _errno, __sys_errlist, strerror_s, signal, __sys_nerr, _invoke_watson, _invalid_parameter_noinfo_noreturn, exit, raise, _initterm_e, _c_exit, _set_invalid_parameter_handler, abort, _beginthreadex, _exit, _endthreadex, _register_thread_local_exe_atexit_callback, _invalid_parameter_noinfo
### `api-ms-win-crt-stdio-l1-1-0.dll`
__stdio_common_vfprintf, fflush, __stdio_common_vfwprintf, __acrt_iob_func, fgets, _open, _set_fmode, fopen_s, _read, _lseeki64, __p__commode, __stdio_common_vsnprintf_s, fwrite, __stdio_common_vsprintf, _close, ungetc, setvbuf, _fseeki64, fsetpos, fputc, fgetpos, fgetc, _get_stream_buffer_pointers, fopen, puts, fread, fseek, __stdio_common_vswprintf, _write, __stdio_common_vsprintf_s, __stdio_common_vswprintf_s, ftell, __stdio_common_vsscanf, feof, ferror, _fileno, _setmode, fclose, _wfopen, fputs
### `api-ms-win-crt-locale-l1-1-0.dll`
_configthreadlocale, setlocale
### `api-ms-win-crt-environment-l1-1-0.dll`
_putenv_s, getenv, getenv_s, _wgetenv_s
### `api-ms-win-crt-conio-l1-1-0.dll`
_cputs
### `api-ms-win-crt-filesystem-l1-1-0.dll`
_stat64i32, _lock_file, _waccess, _fullpath, _unlink, _fstat64, _stat64, _unlock_file
### `api-ms-win-crt-time-l1-1-0.dll`
_localtime64_s, __timezone, __tzname, _gmtime64_s, _gmtime64, _tzset, _time64, strftime
### `api-ms-win-crt-multibyte-l1-1-0.dll`
_mbsnbcmp

## Debug directory

- CodeView record type: `RSDS` (type 2).
- Referenced PDB: `AITycoonDemo-Win64-Shipping.pdb`.
- PDB GUID: `ab677652-2a43-487b-d12a-b102081f0fb7`; age: `1`.
- Additional records: POGO (type 12), VC feature (type 13), and repro (type 16).
- The PDB is not present in the installed game tree. Ghidra logged that it skipped PDB processing because it could not locate the file.

## Readable string sample (read-only .rdata scan)


- `D:\build\++UE5\Sync\Engine\Source\Runtime\Core\Private\HAL\UnrealMemory.cpp`
- `FArchive does not support FLazyObjectPtr serialization. Use FArchiveUObject instead.`
- `FArchive does not support FObjectPtr serialization. Use FArchiveUObject instead.`
- `FArchive does not support FSoftObjectPtr serialization. Use FArchiveUObject instead.`
- `FArchive does not support FSoftObjectPath serialization. Use FArchiveUObject instead.`
- `FArchive does not support FWeakObjectPtr serialization. Use FArchiveUObject instead.`
- `CoreUObject`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\Core\Private\UObject\UnrealNames.cpp`
- `UnrealGame`
- `ERemoteHeapCoverageFlow::TickSubsystem_LineNotFound_AllocatingServer`
- `ERemoteHeapCoverageFlow::TickSubsystem_LineRemote_Forward`
- `ERemoteHeapCoverageFlow::TickSubsystem_ExclusiveRequest_LineLocked`
- `ERemoteHeapCoverageFlow::TickSubsystem_ExclusiveRequest_FromExclusive`
- `ERemoteHeapCoverageFlow::TickSubsystem_ExclusiveRequest_FromShared_NoPendingWrite`
- `ERemoteHeapCoverageFlow::TickSubsystem_ExclusiveRequest_FromShared_PendingWrite`
- `ERemoteHeapCoverageFlow::TickSubsystem_SharedRequest_LineLocked`
- `ERemoteHeapCoverageFlow::TickSubsystem_SharedRequest_Served`
- `ERemoteHeapCoverageFlow::TickSubsystem_SharedRequest_HasPendingExclusiveUpgrade`
- `ERemoteHeapCoverageFlow::TickRequest_AlreadySatisfied`
- `ERemoteHeapCoverageFlow::TickRequest_NewExclusiveRequest`
- `ERemoteHeapCoverageFlow::TickRequest_BoostExclusiveRequest`
- `ERemoteHeapCoverageFlow::TickRequest_NewReadRequest`
- `ERemoteHeapCoverageFlow::TickRequest_BoostReadRequest`
- `ERemoteHeapCoverageFlow::TickRequest_ReadSkipped_HigherPriorityWrite`
- `ERemoteHeapCoverageFlow::OnLineReceived_ExclusiveRequest_WaitingForAcks`
- `e/Script/CoreUObject`
- `/Script/BlueprintGraph`
- `/Script/UnrealEd`
- `BlueprintCore`
- `Blueprint`
- `BlueprintGeneratedClass`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\Misc\PackageName.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\Serialization\AsyncLoading.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\Serialization\AsyncPackageLoader.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\Serialization\BulkData.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\Serialization\DuplicateDataReader.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Public\UObject\UnrealType.h`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\Serialization\ZenPackageHeader.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\Class.cpp`
- `UObject::GetConfigName() called on class with config name 'None'. Class flags = 0x%08X`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\Field.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Public\UObject\FastReferenceCollector.h`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\GarbageCollection.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\LinkerLoad.cpp`
- `RemoteServerId`
- `ServerId`
- `TickInBar`
- `TicksPerBar`
- `TicksPerBeat`
- `EInputDeviceAnalogStickMask::None`
- `EInputDeviceAnalogStickMask::Left`
- `EInputDeviceAnalogStickMask::Right`
- `EInputDeviceAnalogStickMask`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\LinkerPlaceholderBase.h`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\Obj.cpp`
- `Trying to call UObject::BeginDestroy from outside of UObject::ConditionalBeginDestroy on object %ls. Please fix up the calling code.`
- `Trying to call UObject::FinishDestroy from outside of UObject::ConditionalFinishDestroy on object %ls. Please fix up the calling code.`
- `UObject::GetDetailedInfo`
- `UObject::CanCheckDefaultSubObjects`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\Property.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\PropertyArray.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\PropertyBaseObject.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\PropertyBool.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\PropertyStruct.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\PropertyTypeName.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\ReferenceChainSearch.cpp`
- `Crashing due to uobject leaks (world leaks). See log above for details.`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\ScriptCore.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\UObjectArray.cpp`
- `All UObject delete listeners should be unregistered when shutting down the UObject array`
- `Maximum number of UObjects (%d) exceeded when trying to add %d object(s), make sure you update MaxObjectsInGame/MaxObjectsInEditor/MaxObjectsInProgram in project settings.`
- `UObjectBase::IsValidLowLevelForDestruction`
- `UObjectBase::IsValidLowLevelFast`
- `UObjectProcessRegistrants`
- `UObjectLoadAllCompiledInDefaultProperties`
- `CoreUObject Classes`
- `UObjectLoadAllCompiledInStructs`
- `UObjectLoadAllCompiledInStructs -  CreatePackages (could be optimized!)`
- `ProcessNewlyLoadedUObjects`
- `UObjectBaseInit`
- `UObjectBaseUtility::GetPathName`
- `UObjectBaseUtility::GetFullName`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\UObjectGlobals.cpp`
- `UObject() constructor called but it's not the object that's currently being constructed with NewObject. Maybe you are trying to construct it on the stack, which is not supported.`
- `UObject(const FObjectInitializer&) constructor called but it's not the object that's currently being constructed with NewObject. Maybe you are trying to construct it on the stack, which is not supported.`
- `FObjectInitializer::Get() can only be used inside of UObject-derived class constructor.`
- `Subobjects cannot be created outside of UObject constructors. UObject constructing subobjects cannot be created using new or placement new operator.`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\UObjectHash.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\UObjectLinker.cpp`
- `Tried to get the current ObjectInitializer, but none is set. Please use NewObject to construct new UObject-derived classes.`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\UObject\UObjectThreadContext.cpp`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\CoreUObject\Private\Serialization\AsyncLoading2.cpp`
- `LeftBracket`
- `RightBracket`
- `Gamepad_LeftThumbstick`
- `Gamepad_RightThumbstick`
- `Gamepad_LeftStick_Up`
- `Gamepad_LeftStick_Down`
- `Gamepad_LeftStick_Right`
- `Gamepad_LeftStick_Left`
- `Gamepad_RightStick_Up`
- `Gamepad_RightStick_Down`
- `Gamepad_RightStick_Right`
- `Gamepad_RightStick_Left`
- `Steam_Touch_0`
- `Steam_Touch_1`
- `Steam_Touch_2`
- `Steam_Touch_3`
- `Steam_Back_Left`
- `Steam_Back_Right`
- `Vive_Left_Trackpad_2D`
- `Vive_Left_Trackpad_X`
- `Vive_Left_Trackpad_Y`
- `Vive_Left_Trackpad_Click`
- `Vive_Left_Trackpad_Touch`
- `Vive_Left_Trackpad_Up`
- `Vive_Left_Trackpad_Down`
- `Vive_Left_Trackpad_Left`
- `Vive_Left_Trackpad_Right`
- `Vive_Right_Trackpad_2D`
- `Vive_Right_Trackpad_X`
- `Vive_Right_Trackpad_Y`
- `Vive_Right_Trackpad_Click`
- `Vive_Right_Trackpad_Touch`
- `Vive_Right_Trackpad_Up`
- `Vive_Right_Trackpad_Down`
- `Vive_Right_Trackpad_Left`
- `Vive_Right_Trackpad_Right`
- `MixedReality_Left_Thumbstick_2D`
- `MixedReality_Left_Thumbstick_X`
- `MixedReality_Left_Thumbstick_Y`
- `MixedReality_Left_Thumbstick_Click`
- `MixedReality_Left_Thumbstick_Up`
- `MixedReality_Left_Thumbstick_Down`
- `MixedReality_Left_Thumbstick_Left`
- `MixedReality_Left_Thumbstick_Right`
- `MixedReality_Left_Trackpad_2D`
- `MixedReality_Left_Trackpad_X`
- `MixedReality_Left_Trackpad_Y`
- `MixedReality_Left_Trackpad_Click`
- `MixedReality_Left_Trackpad_Touch`
- `MixedReality_Left_Trackpad_Up`
- `MixedReality_Left_Trackpad_Down`
- `MixedReality_Left_Trackpad_Left`
- `MixedReality_Left_Trackpad_Right`
- `MixedReality_Right_Thumbstick_2D`
- `MixedReality_Right_Thumbstick_X`
- `MixedReality_Right_Thumbstick_Y`
- `MixedReality_Right_Thumbstick_Click`
- `MixedReality_Right_Thumbstick_Up`
- `MixedReality_Right_Thumbstick_Down`
- `MixedReality_Right_Thumbstick_Left`
- `MixedReality_Right_Thumbstick_Right`
- `MixedReality_Right_Trackpad_2D`
- `MixedReality_Right_Trackpad_X`
- `MixedReality_Right_Trackpad_Y`
- `MixedReality_Right_Trackpad_Click`
- `MixedReality_Right_Trackpad_Touch`
- `MixedReality_Right_Trackpad_Up`
- `MixedReality_Right_Trackpad_Down`
- `MixedReality_Right_Trackpad_Left`
- `MixedReality_Right_Trackpad_Right`
- `OculusTouch_Left_Thumbstick_2D`
- `OculusTouch_Left_Thumbstick_X`
- `OculusTouch_Left_Thumbstick_Y`
- `OculusTouch_Left_Thumbstick_Click`
- `OculusTouch_Left_Thumbstick_Touch`
- `OculusTouch_Left_Thumbstick_Up`
- `OculusTouch_Left_Thumbstick_Down`
- `OculusTouch_Left_Thumbstick_Left`
- `OculusTouch_Left_Thumbstick_Right`
- `OculusTouch_Right_Thumbstick_2D`
- `OculusTouch_Right_Thumbstick_X`
- `OculusTouch_Right_Thumbstick_Y`
- `OculusTouch_Right_Thumbstick_Click`
- `OculusTouch_Right_Thumbstick_Touch`
- `OculusTouch_Right_Thumbstick_Up`
- `OculusTouch_Right_Thumbstick_Down`
- `OculusTouch_Right_Thumbstick_Left`
- `OculusTouch_Right_Thumbstick_Right`
- `ValveIndex_Left_Thumbstick_2D`
- `ValveIndex_Left_Thumbstick_X`
- `ValveIndex_Left_Thumbstick_Y`
- `ValveIndex_Left_Thumbstick_Click`
- `ValveIndex_Left_Thumbstick_Touch`
- `ValveIndex_Left_Thumbstick_Up`
- `ValveIndex_Left_Thumbstick_Down`
- `ValveIndex_Left_Thumbstick_Left`
- `ValveIndex_Left_Thumbstick_Right`
- `ValveIndex_Left_Trackpad_2D`
- `ValveIndex_Left_Trackpad_X`
- `ValveIndex_Left_Trackpad_Y`
- `ValveIndex_Left_Trackpad_Force`
- `ValveIndex_Left_Trackpad_Touch`
- `ValveIndex_Left_Trackpad_Up`
- `ValveIndex_Left_Trackpad_Down`
- `ValveIndex_Left_Trackpad_Left`
- `ValveIndex_Left_Trackpad_Right`
- `ValveIndex_Right_Thumbstick_2D`
- `ValveIndex_Right_Thumbstick_X`
- `ValveIndex_Right_Thumbstick_Y`
- `ValveIndex_Right_Thumbstick_Click`
- `ValveIndex_Right_Thumbstick_Touch`
- `ValveIndex_Right_Thumbstick_Up`
- `ValveIndex_Right_Thumbstick_Down`
- `ValveIndex_Right_Thumbstick_Left`
- `ValveIndex_Right_Thumbstick_Right`
- `ValveIndex_Right_Trackpad_2D`
- `ValveIndex_Right_Trackpad_X`
- `ValveIndex_Right_Trackpad_Y`
- `ValveIndex_Right_Trackpad_Force`
- `ValveIndex_Right_Trackpad_Touch`
- `ValveIndex_Right_Trackpad_Up`
- `ValveIndex_Right_Trackpad_Down`
- `ValveIndex_Right_Trackpad_Left`
- `ValveIndex_Right_Trackpad_Right`
- `AppStatusTracker`
- `SharedImageConstRefBlueprint`
- `ENavigationSource::FocusedWidget`
- `ENavigationSource::WidgetUnderCursor`
- `SlateWidgetStyle`
- `EWidgetPixelSnapping::Inherit`
- `EWidgetPixelSnapping::Disabled`
- `EWidgetPixelSnapping::SnapToPixel`
- `EWidgetPixelSnapping`
- `EFocusCause::OtherWidgetLostFocus`
- `EWidgetNavigationRoutingPolicy::AcceptFocus`
- `EWidgetNavigationRoutingPolicy::RouteToTopMostChild`
- `EWidgetNavigationRoutingPolicy::RouteToBottomMostChild`
- `EWidgetNavigationRoutingPolicy::RouteToLeftMostChild`
- `EWidgetNavigationRoutingPolicy::RouteToRightMostChild`
- `EWidgetNavigationRoutingPolicy::RouteToTopLeftChild`
- `EWidgetNavigationRoutingPolicy::RouteToTopRightChild`
- `EWidgetNavigationRoutingPolicy::RouteToBottomLeftChild`
- `EWidgetNavigationRoutingPolicy::RouteToBottomRightChild`
- `EWidgetNavigationRoutingPolicy::MAX`
- `EWidgetNavigationRoutingPolicy::Default`
- `EWidgetNavigationRoutingPolicy`
- `EWidgetClipping::Inherit`
- `EWidgetClipping::ClipToBounds`
- `EWidgetClipping::ClipToBoundsWithoutIntersecting`
- `EWidgetClipping::ClipToBoundsAlways`
- `EWidgetClipping::OnDemand`
- `EWidgetClipping`
- `bHasUObject`
- `Starship/Common/unreal-circle-thick`
- `UnrealCircle.Thick`
- `Starship/Common/unreal-circle-thin`
- `UnrealCircle.Thin`
- `Starship/Common/unreal-small`
- `Starship/Common/server`
- `Icons.Server`
- `Starship/Common/blueprint`
- `Icons.Blueprints`
- `Starship/CoreWidgets/ProgressBar/ProgressMarquee`
- `Starship/CoreWidgets/NumericEntryBox/NarrowDecorator`
- `NotificationList.WidgetText`
- `Starship/CoreWidgets/Window/minimize`
- `Starship/CoreWidgets/Window/maximize`
- `Starship/CoreWidgets/Window/restore`
- `Starship/CoreWidgets/Window/enter_fullscreen`
- `Starship/CoreWidgets/Window/exit_fullscreen`
- `Starship/CoreWidgets/Window/close`
- `Icons/icon_tab_WidgetReflector_16x`
- `WidgetReflector.TabIcon`
- `Icons/icon_tab_WidgetReflector_40x`
- `WidgetReflector.Icon`
- `WidgetReflector.Icon.Small`
- `WidgetReflector.FocusableCheck`
- `Starship/CoreWidgets/FilterBar/FilterColorSegment`
- `Launcher/Instance_Server`
- `Launcher.Instance_Server`
- `Starship/CoreWidgets/ComboBox/wide-chevron-down`
- `Starship/CoreWidgets/CheckBox/check`
- `Starship/CoreWidgets/CheckBox/indeterminate`
- `/Starship/CoreWidgets/SegmentedBox/left`
- `/Starship/CoreWidgets/SegmentedBox/right`
- `/Starship/CoreWidgets/CheckBox/radio-off`
- `/Starship/CoreWidgets/CheckBox/radio-on`
- `Starship/CoreWidgets/TableView/PinnedItemShadow`
- `Starship/CoreWidgets/TableView/sort-up-arrow`
- `Starship/CoreWidgets/TableView/sort-down-arrow`
- `Starship/CoreWidgets/TableView/sort-up-arrows`
- `Starship/CoreWidgets/TableView/sort-down-arrows`
- `Menu.WidgetBorder`
- `Icons/Icon_tab_WidgetReflector_16x`
- `Icons/Icon_tab_WidgetReflector_40x`
- `UMGCoreStyle`
- `SCompoundWidget`
- `SNullWidgetContent`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\SlateCore\Private\Widgets\SWindow.cpp`
- `EMultiBlockType::Widget`
- `SWeakWidget`
- `SAppIconWidget`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\Slate\Public\Widgets\Input\SMenuAnchor.h`
- `SMultiBoxWidget`
- `STableRow< TSharedPtr<SWidget> >`
- `STileView< TSharedPtr<SWidget> >`
- `SCustomToolbarPreviewWidget`
- `D:\build\++UE5\Sync\Engine\Source\Runtime\Slate\Private\Framework\MultiBox\SWidgetBlock.cpp`

## Interpretation and decompilation boundary

The PE sections contain compiled native code (`.text`) and runtime data. Ghidra can translate reachable machine-code functions into approximate C-like pseudocode. It cannot reconstruct original source comments, local variable names, source file layout, templates/macros, or exact Blueprint graphs from this executable alone. Unreal reflection metadata and packaged assets may provide class/property names, but the native binary remains a compiled Shipping build. Absence of a PDB/CodeView record is strong evidence that matching native debug symbols are not embedded in this executable; it does not rule out a separate private PDB held by the developer.