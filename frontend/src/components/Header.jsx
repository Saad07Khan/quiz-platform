import { Link } from 'react-router-dom';

function Header() {
  return (
    <header className="bg-white shadow-sm">
      <nav className="container mx-auto px-4 py-4">
        <div className="flex items-center justify-between">
          <Link to="/" className="flex items-center space-x-2">
            <div className="text-2xl font-bold text-primary-600">MINE</div>
            <span className="text-gray-600">Quiz Platform</span>
          </Link>
          <div className="text-sm text-gray-500">
            Muslim Intellectual Network for Empowerment
          </div>
        </div>
      </nav>
    </header>
  );
}

export default Header;
