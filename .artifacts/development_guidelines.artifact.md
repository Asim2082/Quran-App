# Quran App Development Guidelines & Prevention Checklist

To ensure that common issues (such as compilation errors, blank UI states, memory leaks, lint warnings, and missing layout constraints) do not repeat in future development, follow this engineering checklist and architectural standard.

## 1. View Binding Initialization
- **Rule**: Never call `.BindingClassName.inflate()` as a method on an uninitialized `binding` instance property.
- **Correct Pattern**:
  ```kotlin
  private lateinit var binding: FragmentExampleBinding

  override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
      binding = FragmentExampleBinding.inflate(inflater, container, false)
      return binding.root
  }
  ```

## 2. Heavy Operations & Background Threading (Coroutines)
- **Rule**: Never perform heavy tasks (such as parsing large JSON, database queries, file I/O, or PDF rendering) synchronously on the main thread.
- **Correct Pattern**:
  ```kotlin
  lifecycleScope.launch(Dispatchers.IO) {
      // Heavy computation / File I/O / PDF Rendering
      withContext(Dispatchers.Main) {
          // Update UI & hide progress bar
      }
  }
  ```

## 3. PDF Rendering & Memory Management
- **Rule**:
  - Always copy compressed assets to `context.cacheDir` before opening them with `ParcelFileDescriptor` and `PdfRenderer`.
  - Always scale down large PDF page dimensions (e.g. max width 1080px) to prevent `OutOfMemoryError`.
  - Always clean up bitmaps in `onDestroyView()` to prevent memory leaks.

## 4. XML Layout Best Practices
- **ConstraintLayout**: Every view inside a `ConstraintLayout` must have both vertical and horizontal constraints (no floating views).
- **String Resources**: Never hardcode user-facing text in XML layouts; always use `@string/...` resources.
- **Accessibility**: Provide `contentDescription` on ImageButtons and ImageViews.
