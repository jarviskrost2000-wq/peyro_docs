class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.closeButton.setOnClickListener {
            binding.messageBoxCard.visibility = View.GONE
        }

        // Example: show or update the box when needed
        showMessage("Hello")
    }

    fun showMessage(message: String) {
        binding.messageTextView.text = message
        binding.messageBoxCard.visibility = View.VISIBLE
    }
}
